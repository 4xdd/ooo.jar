#!/usr/bin/env python3
"""Apply Minecraft 1.20.1 Mojang mappings to decompiled m_/f_ identifiers."""

from __future__ import annotations

import re
import sys
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA_ROOT = ROOT / "src" / "main" / "java"
MAPPINGS = Path("/tmp/mc-1.20.1-mappings.txt")

SKIP_FILES = {
    "Ashes1ashesMod.java",
    "Ashes1ashesModVariables.java",
}

METHOD_LINE = re.compile(
    r"^\s*(?:\d+:\d+:)?(?P<ret>[\w.$\[\]<>?, ]+)\s+(?P<name>\w+)\((?P<args>.*)\)\s*->\s*(?P<obf>\S+)\s*$"
)
FIELD_LINE = re.compile(
    r"^\s*(?P<type>[\w.$\[\]<>?, ]+)\s+(?P<name>\w+)\s*->\s*(?P<obf>\S+)\s*$"
)
CLASS_LINE = re.compile(r"^(?P<dotted>[\w.$]+)\s+->\s+(?P<obf>\w+):\s*$")
MF_NAME = re.compile(r"^[mf]_\d+_$")
USED_MF = re.compile(r"(?:\b[A-Z][\w$]*\.)?([mf]_\d+_)")

MCP_CANDIDATES = [
    Path(
        "/home/mikus/.local/share/PrismLauncher/libraries/de/oceanlabs/mcp/"
        "mcp_config/1.20.1-20230612.114412/"
        "mcp_config-1.20.1-20230612.114412-mappings-merged.txt"
    ),
]


def simple_name(dotted: str) -> str:
    return dotted.rsplit(".", 1)[-1]


def build_internal_class_map(mcp_path: Path) -> dict[str, str]:
    mapping: dict[str, str] = {}
    for raw in mcp_path.read_text(encoding="utf-8").splitlines():
        if raw.startswith("\t"):
            continue
        parts = raw.split()
        if len(parts) >= 2 and "/" in parts[1]:
            mapping[parts[0]] = parts[1].replace("/", ".")
    return mapping


def resolve_type(token: str, internal_map: dict[str, str]) -> str:
    arrays = ""
    while token.startswith("["):
        arrays += "[]"
        token = token[1:]

    if token.startswith("L") and token.endswith(";"):
        internal = token[1:-1].split("/")[-1] if "/" in token else token[1:-1]
        dotted = internal_map.get(internal)
        if dotted:
            return dotted + arrays
        return token[1:-1].replace("/", ".") + arrays

    primitives = {
        "I": "int",
        "J": "long",
        "Z": "boolean",
        "F": "float",
        "D": "double",
        "B": "byte",
        "C": "char",
        "S": "short",
        "V": "void",
    }
    return primitives.get(token, token) + arrays


def java_desc_to_internal(desc: str, internal_map: dict[str, str]) -> str:
    """Convert MCP descriptor to ProGuard-style signature text."""
    if not desc.startswith("("):
        return desc

    args, ret = desc[1:].split(")", 1)
    parts: list[str] = []
    i = 0
    while i < len(args):
        if args[i] == "L":
            end = args.index(";", i)
            parts.append(resolve_type(args[i : end + 1], internal_map))
            i = end + 1
        elif args[i] == "[":
            start = i
            while args[i] == "[":
                i += 1
            if args[i] == "L":
                end = args.index(";", i)
                i = end + 1
            else:
                i += 1
            parts.append(resolve_type(args[start:i], internal_map))
        else:
            parts.append(resolve_type(args[i], internal_map))
            i += 1

    ret_name = resolve_type(ret, internal_map)
    if parts:
        return f"({', '.join(parts)}){ret_name}"
    return f"(){ret_name}"


def normalize_sig(sig: str) -> str:
    return sig.replace(", ", ",").replace(" ", "")


def parse_proguard_mappings(
    path: Path,
) -> tuple[dict[tuple[str, str, str], str], dict[tuple[str, str], str], dict[str, str], dict[str, str]]:
    method_members: dict[tuple[str, str, str], str] = {}
    field_members: dict[tuple[str, str], str] = {}
    obf_class_to_dotted: dict[str, str] = {}
    direct: dict[str, str] = {}
    current_class: str | None = None

    for raw in path.read_text(encoding="utf-8").splitlines():
        if not raw.strip() or raw.startswith("#"):
            continue

        class_match = CLASS_LINE.match(raw)
        if class_match:
            current_class = class_match.group("dotted")
            obf_class_to_dotted[class_match.group("obf")] = current_class
            continue

        if " -> " not in raw or current_class is None:
            continue

        left, right = raw.rsplit(" -> ", 1)
        obf = right.strip()
        if not obf or obf in {"<init>", "<clinit>"}:
            continue

        if MF_NAME.match(obf):
            method_match = METHOD_LINE.match(raw)
            if method_match:
                direct[obf] = method_match.group("name")
                continue
            field_match = FIELD_LINE.match(raw)
            if field_match:
                direct[obf] = field_match.group("name")
                continue

        method_match = METHOD_LINE.match(raw)
        if method_match:
            args = method_match.group("args").strip()
            sig = normalize_sig(
                f"({args}){method_match.group('ret').strip()}"
                if args
                else f"(){method_match.group('ret').strip()}"
            )
            method_members[(current_class, obf, sig)] = method_match.group("name")
            continue

        field_match = FIELD_LINE.match(raw)
        if field_match:
            field_members[(current_class, obf)] = field_match.group("name")

    return method_members, field_members, obf_class_to_dotted, direct


def lookup_member(
    dotted: str,
    obf: str,
    desc: str,
    method_members: dict[tuple[str, str, str], str],
    field_members: dict[tuple[str, str], str],
    internal_map: dict[str, str],
) -> str | None:
    if desc.startswith("("):
        sig = normalize_sig(java_desc_to_internal(desc, internal_map))
        return method_members.get((dotted, obf, sig))
    return field_members.get((dotted, obf))


def parse_mcp_merged(
    path: Path,
    method_members: dict[tuple[str, str, str], str],
    field_members: dict[tuple[str, str], str],
    obf_class_to_dotted: dict[str, str],
) -> dict[str, list[tuple[str, str]]]:
    targets: dict[str, list[tuple[str, str]]] = defaultdict(list)
    internal_map = build_internal_class_map(path)
    current_obf_class: str | None = None

    for raw in path.read_text(encoding="utf-8").splitlines():
        if not raw.startswith("\t"):
            parts = raw.split()
            if parts:
                current_obf_class = parts[0]
            continue
        if raw.startswith("\t\t"):
            continue

        parts = raw.strip().split()
        if len(parts) == 2:
            member_obf, mname = parts[0], parts[1]
            desc = ""
        elif len(parts) >= 3:
            member_obf, desc, mname = parts[0], parts[1], parts[2]
        else:
            continue

        if not MF_NAME.match(mname):
            continue

        dotted = obf_class_to_dotted.get(current_obf_class or "", current_obf_class or "")
        readable = lookup_member(
            dotted, member_obf, desc, method_members, field_members, internal_map
        )
        if readable:
            targets[mname].append((dotted, readable))

    return targets


def collect_used_names(java_root: Path) -> set[str]:
    used: set[str] = set()
    for path in java_root.rglob("*.java"):
        if path.name in SKIP_FILES:
            continue
        used.update(USED_MF.findall(path.read_text(encoding="utf-8")))
    return used


def build_replacement_map(path: Path, used: set[str]) -> dict[str, str]:
    method_members, field_members, obf_class_to_dotted, direct = parse_proguard_mappings(path)
    replacements: dict[str, str] = {}

    for mname, readable in direct.items():
        if mname in used:
            replacements[mname] = readable

    mcp_path = next((p for p in MCP_CANDIDATES if p.exists()), None)
    if mcp_path is None:
        print(
            f"Warning: MCP merged mappings not found; only direct entries in {path} apply.",
            file=sys.stderr,
        )
        return replacements

    mcp_targets = parse_mcp_merged(
        mcp_path, method_members, field_members, obf_class_to_dotted
    )

    for mname, entries in mcp_targets.items():
        if mname not in used:
            continue

        unique = list(dict.fromkeys(entries))
        if len(unique) == 1:
            replacements[mname] = unique[0][1]
            continue

        for dotted, readable in unique:
            qualified = f"{simple_name(dotted)}.{mname}"
            replacements[qualified] = f"{simple_name(dotted)}.{readable}"

    return replacements


def apply_mapping(text: str, mapping: dict[str, str]) -> tuple[str, int]:
    replacements = 0
    for obf in sorted(mapping, key=len, reverse=True):
        readable = mapping[obf]
        if obf in text:
            count = text.count(obf)
            text = text.replace(obf, readable)
            replacements += count
    return text, replacements


def main() -> None:
    if not MAPPINGS.exists():
        print(f"Mappings file not found: {MAPPINGS}", file=sys.stderr)
        sys.exit(1)

    used = collect_used_names(JAVA_ROOT)
    mapping = build_replacement_map(MAPPINGS, used)
    print(f"Loaded {len(mapping)} replacements for {len(used)} used m_/f_ identifiers")

    total_replacements = 0
    changed_files = 0
    for path in sorted(JAVA_ROOT.rglob("*.java")):
        if path.name in SKIP_FILES:
            continue
        original = path.read_text(encoding="utf-8")
        updated, count = apply_mapping(original, mapping)
        if updated != original:
            path.write_text(updated, encoding="utf-8")
            changed_files += 1
            total_replacements += count
            print(f"  {path.relative_to(JAVA_ROOT)}: {count} replacements")

    print(f"Updated {changed_files} files ({total_replacements} total replacements)")


if __name__ == "__main__":
    main()
