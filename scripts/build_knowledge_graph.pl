#!/usr/bin/env perl
use strict;
use warnings;
use utf8;
use JSON::PP;
use File::Path qw(make_path);
use POSIX qw(strftime);

my $repo_root = $ARGV[0] || ".";
my $out_file  = $ARGV[1] || "$repo_root/android/app/src/main/assets/knowledge_graph.json";

my @domain_defs = (
    { id => "01_Foundations",       order => 1, prefix => "F",   name => "公共数学物理与高阶底座",     englishName => "Foundations" },
    { id => "02_HEP_PH_QCD",        order => 2, prefix => "QCD", name => "强相互作用、核物理与 QCD",   englishName => "HEP-PH QCD" },
    { id => "03_HEP_PH_EW_BSM",     order => 3, prefix => "EW",  name => "电弱、味、粒子导论与 BSM",   englishName => "EW & BSM" },
    { id => "04_HEP_TH_Formal",     order => 4, prefix => "TH",  name => "经典/形式场论、弦论与量子引力", englishName => "HEP-TH Formal" },
    { id => "05_Gravity_Cosmology", order => 5, prefix => "COS", name => "经典天体、广义相对论与宇宙学", englishName => "Gravity & Cosmology" },
    { id => "06_Condensed_Matter",  order => 6, prefix => "CM",  name => "固体物理、凝聚态与量子多体",  englishName => "Condensed Matter" },
    { id => "07_Quantum_Physics",   order => 7, prefix => "QP",  name => "量子力学、原子激光与量子信息", englishName => "Quantum Physics" },
);

my %dom_order = (
    F => 1, QCD => 2, EW => 3, TH => 4, COS => 5, CM => 6, QP => 7
);

sub trim {
    my ($s) = @_;
    return "" unless defined $s;
    $s =~ s/^\s+|\s+$//g;
    return $s;
}

sub parse_frontmatter {
    my ($text) = @_;
    my %fm;
    if ($text =~ /\A---\s*\n(.*?)\n---\s*\n/s) {
        my $block = $1;
        for my $line (split /\n/, $block) {
            if ($line =~ /^([a-z_]+):\s*(.*)$/) {
                my ($k, $v) = ($1, trim($2));
                $v =~ s/^"(.*)"$/$1/;
                $fm{$k} = $v;
            }
        }
    }
    return %fm;
}

sub parse_bullets {
    my ($section_text) = @_;
    my @items;
    my $cur;
    for my $line (split /\n/, $section_text) {
        if ($line =~ /^\s*(?:[-*]|\d+\.)\s+(.*)$/) {
            push @items, trim($cur) if defined $cur && length(trim($cur));
            $cur = $1;
        } elsif ($line =~ /^\s*$/ ) {
            next;
        } elsif (defined $cur && $line =~ /^\s+(.+)$/) {
            $cur .= " " . trim($1);
        }
    }
    push @items, trim($cur) if defined $cur && length(trim($cur));
    return \@items;
}

sub parse_checkpoints {
    my ($section_text) = @_;
    my %cp = (l2 => "", l3 => "", l4 => "");
    my $items = parse_bullets($section_text);
    for my $it (@$items) {
        if ($it =~ /\*\*L2\s*判据\*\*[：:]\s*(.*)$/i) {
            $cp{l2} = trim($1);
        } elsif ($it =~ /\*\*L3\s*判据\*\*[：:]\s*(.*)$/i) {
            $cp{l3} = trim($1);
        } elsif ($it =~ /\*\*L4\s*判据\*\*[：:]\s*(.*)$/i) {
            $cp{l4} = trim($1);
        }
    }
    return \%cp;
}

sub extract_section {
    my ($body, $heading_re) = @_;
    if ($body =~ /####\s+(?:$heading_re)\s*\n(.*?)(?=\n####\s|\n---\s*$|\z)/s) {
        return trim($1);
    }
    return "";
}

sub id_cmp {
    my ($x, $y) = @_;
    $x =~ /^([A-Z]+)(\d+)\.(\d+)$/;
    my ($dx, $mx, $nx) = ($1, $2, $3);
    $y =~ /^([A-Z]+)(\d+)\.(\d+)$/;
    my ($dy, $my, $ny) = ($1, $2, $3);
    return ($dom_order{$dx} <=> $dom_order{$dy}) || ($mx <=> $my) || ($nx <=> $ny);
}

my (@domains, @modules, @nodes, %seen_nodes);
my %tier_counts = (core => 0, branch => 0, interface => 0);

for my $d (@domain_defs) {
    my $dir = "$repo_root/$d->{id}";
    opendir(my $dh, $dir) or die "Cannot open directory $dir: $!";
    my @files = sort grep { /\.md$/ && -f "$dir/$_" } readdir($dh);
    closedir($dh);

    # Sort modules numerically by prefix number (F1, F2, ..., F10)
    @files = sort {
        my ($na) = $a =~ /^[A-Z]+(\d+)_/;
        my ($nb) = $b =~ /^[A-Z]+(\d+)_/;
        ($na // 999) <=> ($nb // 999) || $a cmp $b;
    } @files;

    my @dom_mod_ids;
    for my $fname (@files) {
        my $rel_path = "$d->{id}/$fname";
        my $abs_path = "$repo_root/$rel_path";
        open my $fh, "<:encoding(UTF-8)", $abs_path or die "Cannot open $abs_path: $!";
        local $/;
        my $text = <$fh>;
        close $fh;

        my %fm = parse_frontmatter($text);
        my $mod_id = $fm{module} || die "Missing module in frontmatter: $rel_path\n";
        my $mod_title = $fm{title} || $mod_id;
        push @dom_mod_ids, $mod_id;

        my @mod_node_ids;
        my @parts = split /^### ([A-Z]+\d+\.\d+)\s+([^\n]+)\n/m, $text;
        shift @parts;

        for (my $i = 0; $i < @parts; $i += 3) {
            my $nid   = trim($parts[$i]);
            my $title = trim($parts[$i+1]);
            my $body  = $parts[$i+2];
            $body =~ s/\n---\s*\z//s;
            $body = trim($body);

            die "Duplicate node ID $nid in $rel_path\n" if $seen_nodes{$nid}++;
            push @mod_node_ids, $nid;

            my ($tier_raw, $p_raw, $u_raw) = ("", "", "");
            if ($body =~ /- \*\*分层\*\*：`([^`]+)`\s*\|\s*\*\*前置依赖\*\*：([^\n]*?)\s*\|\s*\*\*解锁下游\*\*：([^\n]*)/) {
                ($tier_raw, $p_raw, $u_raw) = ($1, $2, $3);
            } else {
                die "Missing tier/dependency metadata in $nid ($rel_path)\n";
            }

            my $tier_key = "core";
            if ($tier_raw =~ /分支拓展/) {
                $tier_key = "branch";
                $tier_counts{branch}++;
            } elsif ($tier_raw =~ /跨界接口/) {
                $tier_key = "interface";
                $tier_counts{interface}++;
            } else {
                $tier_counts{core}++;
            }

            my $target_level = "L3";
            if ($body =~ /- \*\*当前等级\*\*：`[^`]+`\s*\|\s*\*\*目标等级\*\*：`([^`]+)`/) {
                $target_level = trim($1);
            }

            my @prereqs = ($p_raw =~ /([A-Z]+\d+\.\d+)/g);
            my @unlocks = ($u_raw =~ /([A-Z]+\d+\.\d+)/g);

            my $core_sec = extract_section($body, "核心内容清单");
            my $cp_sec   = extract_section($body, "硬核自检判据");
            my $trap_sec = extract_section($body, '常见“伪懂陷阱”|常见"伪懂陷阱"|常见伪懂陷阱');
            my $ref_sec  = extract_section($body, "经典教材与综述锚点");

            push @nodes, {
                id              => $nid,
                domainId        => $d->{id},
                moduleId        => $mod_id,
                title           => $title,
                tier            => $tier_key,
                tierLabel       => $tier_raw,
                targetLevel     => $target_level,
                prerequisites   => \@prereqs,
                unlocks         => \@unlocks,
                coreTopics      => parse_bullets($core_sec),
                checkpoints     => parse_checkpoints($cp_sec),
                falseKnownTraps => parse_bullets($trap_sec),
                references      => parse_bullets($ref_sec),
                rawMarkdown     => "### $nid $title\n\n$body",
            };
        }

        push @modules, {
            id       => $mod_id,
            domainId => $d->{id},
            title    => $mod_title,
            filePath => $rel_path,
            nodeIds  => \@mod_node_ids,
        };
    }

    push @domains, {
        id          => $d->{id},
        order       => $d->{order},
        prefix      => $d->{prefix},
        name        => $d->{name},
        englishName => $d->{englishName},
        moduleIds   => \@dom_mod_ids,
    };
}

# Parse 7 Cross-Domain Conceptual Bridges from 00_Physics_Master_Map.md
my @bridges;
my $master_path = "$repo_root/00_Physics_Master_Map.md";
if (-f $master_path) {
    open my $mfh, "<:encoding(UTF-8)", $master_path or die "Cannot open $master_path: $!";
    local $/;
    my $mtxt = <$mfh>;
    close $mfh;

    if ($mtxt =~ /## 3\. 跨领域概念统一桥梁图.*?```mermaid\n(.*?)```/s) {
        my $bblock = $1;
        while ($bblock =~ /subgraph\s+(B\d+)\["([^"]+)"\](.*?)end/sg) {
            my ($bid, $btitle, $bbody) = ($1, $2, $3);
            my @nids;
            my %seen;
            while ($bbody =~ /([A-Z]+\d+_\d+)\[/g) {
                (my $nid = $1) =~ s/_/./;
                if (exists $seen_nodes{$nid} && !$seen{$nid}++) {
                    push @nids, $nid;
                }
            }
            push @bridges, {
                id      => $bid,
                title   => $btitle,
                nodeIds => \@nids,
            };
        }
    }
}

# Extract version from 00_Physics_Master_Map.md
my $version = "4.0";
if (-f $master_path) {
    open my $mfh, "<:encoding(UTF-8)", $master_path or die $!;
    local $/;
    my $mtxt = <$mfh>;
    close $mfh;
    my %mfm = parse_frontmatter($mtxt);
    $version = $mfm{version} if $mfm{version};
}

@nodes = sort { id_cmp($a->{id}, $b->{id}) } @nodes;
for my $node (@nodes) {
    for my $level (qw(l2 l3 l4)) {
        die "$node->{id} missing $level checkpoint\n"
            unless length trim($node->{checkpoints}{$level});
    }
}

my $payload = {
    version     => $version,
    generatedAt => strftime("%Y-%m-%dT%H:%M:%SZ", gmtime()),
    stats       => {
        totalDomains   => scalar(@domains),
        totalModules   => scalar(@modules),
        totalNodes     => scalar(@nodes),
        totalBridges   => scalar(@bridges),
        coreCount      => $tier_counts{core},
        branchCount    => $tier_counts{branch},
        interfaceCount => $tier_counts{interface},
    },
    domains => \@domains,
    modules => \@modules,
    nodes   => \@nodes,
    bridges => \@bridges,
};

my ($out_dir) = $out_file =~ m{^(.*)/[^/]+$};
make_path($out_dir) if defined $out_dir && !-d $out_dir;

my $json = JSON::PP->new->utf8->canonical->pretty->encode($payload);
open my $out, ">:raw", $out_file or die "Cannot write $out_file: $!";
print $out $json;
close $out;

binmode(STDOUT, ":utf8");
printf "Compiled %d domains, %d modules, %d nodes (%d core / %d branch / %d interface), %d bridges -> %s (%d bytes)\n",
    scalar(@domains), scalar(@modules), scalar(@nodes),
    $tier_counts{core}, $tier_counts{branch}, $tier_counts{interface},
    scalar(@bridges), $out_file, length($json);
