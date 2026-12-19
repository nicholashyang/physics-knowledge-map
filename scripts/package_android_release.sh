#!/usr/bin/env bash
# Sign the same release build for manual installation and for the pre-0.3.1 updater.
set -euo pipefail

: "${ANDROID_HOME:?Set ANDROID_HOME to the Android SDK directory}"
keys="${PKM_SIGNING_DIR:-$HOME/.local/share/physics-knowledge-map/signing}"
password_file="${PKM_PASSWORD_FILE:-$HOME/.config/physics-knowledge-map/signing.pass}"
root=$(cd "$(dirname "$0")/.." && pwd)
tools="$ANDROID_HOME/build-tools/${ANDROID_BUILD_TOOLS:-35.0.0}"
output="$root/android/app/build/outputs/apk/release"
unsigned="$output/app-release-unsigned.apk"
version=$(perl -MJSON::PP -0777 -ne 'print decode_json($_)->{elements}[0]{versionName}' "$output/output-metadata.json")
[[ "$version" =~ ^[0-9]+\.[0-9]+\.[0-9]+$ ]] || { echo "Invalid version" >&2; exit 1; }
name="physics-knowledge-map-v$version"
legacy=29e5bf8a1cf0a93555a9ec154f8efeec0baa03e9071a11ec7db3706674f6d7ff
release=8ac68303c91718111fcd65783ff23be84345a71cf512377f2a1d37d6bc44738f
dist="$root/android/dist"

"$tools/zipalign" -c -P 16 4 "$unsigned"
permissions=$("$tools/aapt" dump permissions "$unsigned")
if grep -Eq 'android\.permission\.(REQUEST_INSTALL_PACKAGES|RECEIVE_BOOT_COMPLETED|RECORD_AUDIO|ACCESS_NETWORK_STATE)' <<< "$permissions"; then
    echo "Unexpected installer, microphone or scheduler permissions" >&2
    exit 1
fi

sign_package() {
    local target=$1
    shift
    PKM_STORE_PASSWORD="$(<"$password_file")" "$tools/apksigner" sign \
        --debuggable-apk-permitted false --v4-signing-enabled false \
        --ks "$keys/legacy.p12" --ks-key-alias pkm-legacy --ks-pass env:PKM_STORE_PASSWORD \
        "$@" --out "$output/$target" "$unsigned"
    "$tools/zipalign" -c -P 16 4 "$output/$target"
    "$tools/apksigner" verify --verbose --print-certs "$output/$target"
}

verify_signer() {
    local target=$1 api=$2 expected=$3
    local certs signer="Signer #1"
    certs=$("$tools/apksigner" verify --min-sdk-version "$api" --max-sdk-version "$api" --print-certs "$output/$target")
    # With v3.1, Build Tools 35 prints both signers with explicit platform ranges.
    if [[ "$target" == *-release.apk && "$api" -ge 33 ]]; then
        signer="Signer (minSdkVersion=33, maxSdkVersion=2147483647)"
    fi
    grep -Fqx "$signer certificate SHA-256 digest: $expected" <<< "$certs" || {
        echo "Unexpected signer for $target on API $api" >&2
        exit 1
    }
}

# The old client requires the exact original certificate and exact asset name.
sign_package "$name.apk"
sign_package "$name-release.apk" --next-signer \
    --ks "$keys/release.p12" --ks-key-alias pkm-release --ks-pass env:PKM_STORE_PASSWORD \
    --lineage "$keys/release.lineage" --rotation-min-sdk-version 33
for api in 26 28 32 33 35; do
    verify_signer "$name.apk" "$api" "$legacy"
    if ((api < 33)); then
        verify_signer "$name-release.apk" "$api" "$legacy"
    else
        verify_signer "$name-release.apk" "$api" "$release"
    fi
done
lineage=$("$tools/apksigner" lineage --in "$output/$name-release.apk" --print-certs -v)
grep -Fq "Signer #1 in lineage certificate SHA-256 digest: $legacy" <<< "$lineage"
grep -Fq "Signer #2 in lineage certificate SHA-256 digest: $release" <<< "$lineage"
grep -Fq 'Has installed data capability: true' <<< "${lineage%%Signer #2*}"
grep -Eq 'Has rollback capability +: false' <<< "${lineage%%Signer #2*}"

mkdir -p "$dist"
for file in "$name-release.apk" "$name.apk"; do
    cp "$output/$file" "$dist/$file"
    (cd "$dist" && sha256sum "$file" > "$file.sha256" && sha256sum --check "$file.sha256")
done
