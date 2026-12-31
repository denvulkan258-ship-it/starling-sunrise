#!/usr/bin/env python3
"""Wire the hook/part methods dust_bridge does not implement yet.

Reads the generated `mod_api_generated.rs` (the trait source of truth) plus the
already-diffed list of missing methods, normalises each signature to a fully
qualified `mod_api::` path and appends a body that fires the hook over JNI the
same way every other method in dust_bridge does.

Usage:
    python3 tools/wire_missing_methods.py --generated <mod_api_generated.rs> \\
        --lib <dust_bridge/src/lib.rs> --parts <dust_bridge/src/generated/parts_impl_gen.rs>
"""
import argparse
import json
import os
import re

# Names that must stay bare: primitives plus the generics the traits use.
SKIP = {
    "bool", "char", "str", "usize", "isize",
    "u8", "u16", "u32", "u64", "i8", "i16", "i32", "i64", "f32", "f64",
    "Option", "Vec", "Flow", "Self", "mod_api",
    # Rust keywords that can appear inside a type.
    "dyn", "mut", "ref", "impl", "fn", "const", "static", "type", "where",
    "for", "unsafe", "extern", "crate", "super", "self", "move", "box",
}
RENAME = {"host": "_host", "level": "_level", "context": "_context", "event": "_event"}


def qualify(ty: str) -> str:
    """Prefix every non-primitive identifier in `ty` with `mod_api::`."""
    out = []
    i = 0
    while i < len(ty):
        ch = ty[i]
        if ch == "'":
            # A lifetime: copy it and its name verbatim.
            out.append(ch)
            i += 1
            while i < len(ty) and (ty[i].isalnum() or ty[i] == "_"):
                out.append(ty[i])
                i += 1
            continue
        if ch.isalpha() or ch == "_":
            j = i
            while j < len(ty) and (ty[j].isalnum() or ty[j] == "_"):
                j += 1
            word = ty[i:j]
            before = ty[max(0, i - 9):i]
            if word in SKIP or before == "mod_api::":
                out.append(word)
            else:
                out.append("mod_api::" + word)
            i = j
            continue
        out.append(ch)
        i += 1
    return "".join(out)


def tidy(ty: str) -> str:
    """Collapse the token-stream spacing the generator emits (`Option < bool >`)."""
    ty = ty.replace("mod_api :: ", "mod_api::")
    ty = re.sub(r"\s+", " ", ty).strip()
    ty = re.sub(r"\s*<\s*", "<", ty)
    ty = re.sub(r"\s*>\s*", ">", ty)
    ty = re.sub(r"\s*,\s*", ", ", ty)
    ty = re.sub(r"\s*;\s*", "; ", ty)
    ty = ty.replace("->", " -> ")
    return re.sub(r"\s+", " ", ty).strip()


def split_top(text: str):
    parts, depth, buf = [], 0, ""
    for ch in text:
        if ch in "<([":
            depth += 1
        elif ch in ">)]":
            depth = max(0, depth - 1)
        if ch == "," and depth == 0:
            parts.append(buf)
            buf = ""
        else:
            buf += ch
    if buf.strip():
        parts.append(buf)
    return parts


def normalise(params: str, ret: str):
    out_params = []
    for raw in split_top(params):
        raw = raw.strip()
        if not raw:
            continue
        if ":" not in raw:
            out_params.append(raw)  # `&self`
            continue
        name, ty = raw.split(":", 1)
        name = name.strip()
        ty = tidy(ty)
        ty = qualify(ty)
        out_params.append(f"{RENAME.get(name, name)}: {ty}")
    ret = qualify(tidy(ret)) if ret else ""
    return ", ".join(out_params), ret


def body(name: str, ret: str, part: bool) -> str:
    if part:
        fire = (
            '        let payload = format!(r#"{{"part":"{}"}}"#, self.id);\n'
            f'        let _ = crate::jni::dispatch_hook_json("{name}", &payload);\n'
        )
        if ret == "Flow":
            return (
                '        let payload = format!(r#"{{"part":"{}"}}"#, self.id);\n'
                f'        let (cont, _reply) = crate::jni::dispatch_hook_json("{name}", &payload);\n'
                "        if cont { Flow::Continue } else { Flow::Cancel }\n"
            )
        if ret.startswith("Option"):
            return fire + "        None\n"
        return fire
    if ret == "Flow":
        return (
            "        if ensure_runtime().is_err() {\n"
            "            return Flow::Continue;\n"
            "        }\n"
            f'        if fire_hook_json("{name}", "{{}}") {{ Flow::Continue }} else {{ Flow::Cancel }}\n'
        )
    if ret.startswith("Option"):
        return f'        let _ = fire_hook_json("{name}", "{{}}");\n        None\n'
    return (
        "        if ensure_runtime().is_err() {\n"
        "            return;\n"
        "        }\n"
        f'        let _ = fire_hook_json("{name}", "{{}}");\n'
    )


def method_source(name: str, params: str, ret: str, part: bool) -> str:
    head = f"    fn {name}({params})"
    if ret:
        head += f" -> {ret}"
    head += " {\n"
    return head + body(name, ret, part) + "    }\n"


def insert_into_impl(src: str, selector: str, occurrence: int, addition: str) -> str:
    """Append `addition` just before the closing brace of the Nth matching impl."""
    hits = [m.start() for m in re.finditer(re.escape(selector), src)]
    if len(hits) <= occurrence:
        raise SystemExit(f"impl not found: {selector} #{occurrence}")
    start = src.index("{", hits[occurrence])
    depth = 0
    for i in range(start, len(src)):
        if src[i] == "{":
            depth += 1
        elif src[i] == "}":
            depth -= 1
            if depth == 0:
                return src[:i] + addition + src[i:]
    raise SystemExit(f"unbalanced impl: {selector}")


def main() -> None:
    ap = argparse.ArgumentParser()
    ap.add_argument("--missing", required=True, help="missing_methods.json")
    ap.add_argument("--lib", required=True)
    ap.add_argument("--parts", required=True)
    args = ap.parse_args()

    missing = json.load(open(args.missing, encoding="utf-8"))
    skipped = []

    # 1. impl Hooks for DustBridge
    hooks = missing.get("Hooks", {})
    add = ""
    for name, (params, ret) in hooks.items():
        p, r = normalise(params, ret)
        add += "\n" + method_source(name, p, r, part=False)
    if add:
        lib = open(args.lib, encoding="utf-8").read()
        lib = insert_into_impl(
            lib, "impl Hooks for DustBridge", 0, add
        )
        open(args.lib, "w", encoding="utf-8").write(lib)
        print(f"Hooks: +{len(hooks)} methods")

    # 2. Part impls
    parts = open(args.parts, encoding="utf-8").read()
    # BlockPart appears twice: DustBlockEntityPart (manual, empty) then DustBlockPart.
    occurrence = {"BlockPart": 1}
    for trait, methods in missing.items():
        if trait == "Hooks":
            continue
        add = ""
        for name, (params, ret) in methods.items():
            if name == "explosion_resistance_is_pure":
                skipped.append(f"{trait}::{name}")
                continue
            p, r = normalise(params, ret)
            add += "\n" + method_source(name, p, r, part=True)
        if add:
            parts = insert_into_impl(
                parts, f"impl {trait} for ", occurrence.get(trait, 0), add
            )
            print(f"{trait}: +{len([m for m in methods if m != 'explosion_resistance_is_pure'])} methods")
    open(args.parts, "w", encoding="utf-8").write(parts)
    if skipped:
        print("skipped (trait default, not a hook):", ", ".join(skipped))


if __name__ == "__main__":
    main()
