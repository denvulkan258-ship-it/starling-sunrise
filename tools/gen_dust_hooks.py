#!/usr/bin/env python3
"""
Inventory & stub generator for Sunrise Hooks in dust_bridge.

Reads sunrise-*.map.jsonl and compares against `dispatch_hook("...")` calls
already wired in `sunrise-native-mods/dust_bridge/src/lib.rs`.
"""
import argparse
import json
import re
from collections import Counter


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--map", required=True, help="Path to sunrise-*.map.jsonl")
    ap.add_argument("--lib", required=True, help="Path to dust_bridge/src/lib.rs")
    ap.add_argument("--out", required=True, help="Output report path")
    args = ap.parse_args()

    with open(args.lib, "r", encoding="utf-8") as f:
        lib_src = f.read()
    wired = set(re.findall(r'dispatch_hook(?:_json)?\("([a-zA-Z0-9_]+)"', lib_src))

    hooks = []
    with open(args.map, "r", encoding="utf-8") as f:
        for line in f:
            line = line.strip()
            if not line:
                continue
            obj = json.loads(line)
            if obj.get("k") == "hook":
                hooks.append(obj)

    missing = [h for h in hooks if h.get("name", h.get("id", "").removeprefix("hook:")) not in wired]
    by_side = Counter(h.get("side", "unknown") for h in missing)

    lines = [
        f"Total hooks in catalog: {len(hooks)}",
        f"Already wired in lib.rs: {len(wired)}",
        f"Missing: {len(missing)}",
        f"Missing by side: {dict(by_side)}",
        "",
        "Sample missing hooks (first 40):",
    ]
    for h in missing[:40]:
        name = h.get("name", h.get("id", "").removeprefix("hook:"))
        side = h.get("side", "unknown")
        contract = h.get("contract", "notify")
        lines.append(f"  - {name} ({side}, {contract})")

    with open(args.out, "w", encoding="utf-8") as f:
        f.write("\n".join(lines) + "\n")

    print(f"Wrote {args.out}: {len(wired)} wired / {len(hooks)} total ({len(missing)} missing)")


if __name__ == "__main__":
    main()
