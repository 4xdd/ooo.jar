#!/usr/bin/env python3
"""Replace legacy getCapability(PLAYER_VARIABLES_CAPABILITY) usage."""

from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA_ROOT = ROOT / "src" / "main" / "java"
PROCEDURES = JAVA_ROOT / "nothing" / "its" / "real" / "procedures"

CAPABILITY_ACCESS = re.compile(
    r"\(\(Ashes1ashesModVariables\.PlayerVariables\)"
    r"entity\.getCapability\(Ashes1ashesModVariables\.PLAYER_VARIABLES_CAPABILITY,\s*null\)"
    r"\.orElse\(\(Object\)new Ashes1ashesModVariables\.PlayerVariables\(\)\)\)"
)
IF_PRESENT = re.compile(
    r"entity\.getCapability\(Ashes1ashesModVariables\.PLAYER_VARIABLES_CAPABILITY,\s*null\)"
    r"\.ifPresent\(\s*capability\s*->\s*\{",
    re.MULTILINE,
)


def fix_capabilities(text: str) -> str:
    text = CAPABILITY_ACCESS.sub(
        "Ashes1ashesModVariables.getPlayerVariables(entity)", text
    )

    while True:
        match = IF_PRESENT.search(text)
        if not match:
            break
        start = match.start()
        brace_start = match.end() - 1
        depth = 0
        end = brace_start
        for idx in range(brace_start, len(text)):
            char = text[idx]
            if char == "{":
                depth += 1
            elif char == "}":
                depth -= 1
                if depth == 0:
                    end = idx + 1
                    break
        block = text[brace_start + 1 : end - 1]
        body = "\n".join(
            line[4:] if line.startswith("    ") else line
            for line in block.splitlines()
        ).strip("\n")
        indented_body = "\n".join(
            f"                {line}" if line.strip() else line for line in body.splitlines()
        )
        replacement = (
            "{\n"
            "                Ashes1ashesModVariables.PlayerVariables capability = "
            "Ashes1ashesModVariables.getPlayerVariables(entity);\n"
            f"{indented_body}\n"
            "            }"
        )
        text = text[:start] + replacement + text[end:]

    text = re.sub(r"\n\s*\}\);\s*", "\n", text)
    return text


def main() -> None:
    changed = 0
    for path in sorted(PROCEDURES.glob("*.java")):
        original = path.read_text(encoding="utf-8")
        updated = fix_capabilities(original)
        if updated != original:
            path.write_text(updated, encoding="utf-8")
            changed += 1
            print(f"fixed {path.name}")
    print(f"Updated {changed} procedure files")


if __name__ == "__main__":
    main()
