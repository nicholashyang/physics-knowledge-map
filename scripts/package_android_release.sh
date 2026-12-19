#!/usr/bin/env bash
# Sign an already-built release locally. Private signing material stays off GitHub.
set -euo pipefail

: "${ANDROID_HOME:?Set ANDROID_HOME to the Android SDK directory}"
: "${PKM_KEYSTORE:?Set PKM_KEYSTORE to the local signing keystore path}"
: "${PKM_KEY_ALIAS:?Set PKM_KEY_ALIAS to the signing alias}"

root=$(cd "$(dirname "$0")/.." && pwd)
tools="$ANDROID_HOME/build-tools/${ANDROID_BUILD_TOOLS:-35.0.0}"
output="$root/android/app/build/outputs/apk/release"
unsigned="$output/app-release-unsigned.apk"
version=$(perl -MJSON::PP -0777 -ne 'print decode_json($_)->{elements}[0]{versionName}' "$output/output-metadata.json")
[[ "$version" =~ ^[0-9]+\.[0-9]+\.[0-9]+$ ]] || { echo "Invalid version" >&2; exit 1; }
target="$output/physics-knowledge-map-v$version.apk"

"$tools/zipalign" -c -P 16 4 "$unsigned"
options=(--ks "$PKM_KEYSTORE" --ks-key-alias "$PKM_KEY_ALIAS")
if [[ -n "${PKM_STORE_PASSWORD:-}" ]]; then options+=(--ks-pass env:PKM_STORE_PASSWORD); fi
if [[ -n "${PKM_KEY_PASSWORD:-}" ]]; then options+=(--key-pass env:PKM_KEY_PASSWORD); fi
"$tools/apksigner" sign "${options[@]}" --out "$target" "$unsigned"
"$tools/apksigner" verify --print-certs "$target"
# Keep an installable copy outside Gradle's build directory across clean/rebuilds.
dist="$root/android/dist"
mkdir -p "$dist"
name=$(basename "$target")
cp "$target" "$dist/$name"
(cd "$dist" && sha256sum "$name" > "$name.sha256" && sha256sum --check "$name.sha256")
sha256sum "$dist/$name"
