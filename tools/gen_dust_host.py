#!/usr/bin/env python3
"""
Generator for dust_bridge HostCommand enum, dispatchers, and JNI stubs.

Reads a Sunrise mod-mappings JSONL file (e.g. sunrise-8eb271b3.map.jsonl)
and emits:
  - commands_gen.rs: HostCommand enum (1534 variants) + server/client dispatchers
  - jni_gen.rs: JNI entrypoints that enqueue HostCommand and wait for reply
  - report.txt: coverage breakdown (direct primitive/string vs opaque/handle)

Usage:
  python3 tools/gen_dust_host.py \
      --map /storage/emulated/0/mappings/sunrise-8eb271b3.map.jsonl \
      --out sunrise-native-mods/dust_bridge/src/generated
"""

import argparse
import json
import os
import re
from collections import Counter


def to_pascal(name: str) -> str:
    parts = re.split(r"[^a-zA-Z0-9]+", name)
    return "".join(p[:1].upper() + p[1:] for p in parts if p)


def to_camel(name: str) -> str:
    p = to_pascal(name)
    return p[:1].lower() + p[1:] if p else name


def jni_escape(name: str) -> str:
    return name.replace("_", "_1")


def parse_sig(sig: str):
    """Extract (params, return_type) from a Rust fn signature string."""
    sig_clean = " ".join(sig.split())
    m = re.match(r"fn\s+([a-zA-Z0-9_]+)\s*\((.*)\)\s*(?:->\s*(.+?))?\s*;?\s*$", sig_clean)
    if not m:
        return [], "()"
    params_raw = m.group(2).strip()
    ret = (m.group(3) or "()").strip().rstrip(";").strip()

    params = []
    if params_raw:
        # Split on top-level commas (ignore commas inside <> or () or [])
        depth = 0
        buf = []
        for ch in params_raw:
            if ch in "<([":
                depth += 1
                buf.append(ch)
            elif ch in ">)]":
                depth = max(0, depth - 1)
                buf.append(ch)
            elif ch == "," and depth == 0:
                params.append("".join(buf).strip())
                buf = []
            else:
                buf.append(ch)
        if buf:
            tail = "".join(buf).strip()
            if tail:
                params.append(tail)

    parsed_params = []
    for p in params:
        if p in ("self", "&self", "&mut self"):
            continue
        if ":" in p:
            pname, ptype = p.split(":", 1)
            pname = pname.strip().lstrip("_")
            if not pname:
                pname = "arg"
            ptype = ptype.strip()
            parsed_params.append((pname, ptype))
    return parsed_params, ret


# Map Rust types to (owned_rust_type, jni_type, category)
def map_type(rust_ty: str):
    t = rust_ty.strip()
    if t.startswith("&"):
        inner = t[1:].strip()
        if inner.startswith("mut "):
            inner = inner[4:].strip()
        t = inner

    if t in ("()", ""):
        return ("()", "()", "unit")
    if t == "bool":
        return ("bool", "jboolean", "prim")
    if t in ("i8", "u8"):
        return (t, "jbyte", "prim")
    if t in ("i16", "u16"):
        return (t, "jshort", "prim")
    if t in ("i32", "u32"):
        return (t, "jint", "prim")
    if t in ("i64", "u64", "isize", "usize"):
        return (t, "jlong", "prim")
    if t == "f32":
        return ("f32", "jfloat", "prim")
    if t == "f64":
        return ("f64", "jdouble", "prim")
    if t in ("str", "String", "Identifier"):
        return ("String", "jstring", "string")

    # Complex / domain / trait-object types are transported as JSON or opaque handle string
    return ("String", "jstring", "opaque")


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--map", required=True, help="Path to sunrise-*.map.jsonl")
    ap.add_argument("--out", required=True, help="Output directory for generated files")
    ap.add_argument("--java-pkg", default="io/stainedust/api/HostGenerated", help="JNI class path")
    args = ap.parse_args()

    os.makedirs(args.out, exist_ok=True)

    hosts = []
    with open(args.map, "r", encoding="utf-8") as f:
        for line in f:
            line = line.strip()
            if not line:
                continue
            obj = json.loads(line)
            if obj.get("k") == "host":
                hosts.append(obj)

    by_side = Counter(h.get("side", "unknown") for h in hosts)
    by_public = Counter(h.get("public", "unknown") for h in hosts)
    direct_count = 0
    opaque_count = 0

    cmd_variants = []
    server_arms = []
    client_arms = []
    jni_fns = []
    java_methods = []

    seen_variants = set()
    java_prefix = "Java_" + "_".join(jni_escape(p) for p in args.java_pkg.split("/"))

    for h in hosts:
        trait = h.get("trait", "UnknownTrait")
        method = h.get("method", "unknown")
        side = h.get("side", "both")
        public = h.get("public", "Host")
        sig = h.get("sig", "")
        params, ret = parse_sig(sig)

        variant = f"{to_pascal(trait)}{to_pascal(method)}"
        if variant in seen_variants:
            i = 2
            while f"{variant}{i}" in seen_variants:
                i += 1
            variant = f"{variant}{i}"
        seen_variants.add(variant)

        ret_owned, ret_jni, ret_cat = map_type(ret)
        mapped_params = []
        all_direct = ret_cat != "opaque"
        used_names = set()
        for idx, (pname, ptype) in enumerate(params):
            safe_name = re.sub(r"[^a-zA-Z0-9_]", "_", pname).strip("_")
            if not safe_name or safe_name[0].isdigit() or len(safe_name) > 40 or not re.match(r"^[a-zA-Z_][a-zA-Z0-9_]*$", safe_name):
                safe_name = f"arg{idx}"
            if safe_name in ("type", "match", "ref", "self", "in", "mod", "fn", "move", "loop", "use", "reply", "class", "default", "final", "int", "long", "short", "byte", "char", "float", "double", "boolean", "void", "new", "package", "private", "protected", "public", "static", "super", "this", "throws", "try", "catch", "switch", "case", "while", "for", "do", "if", "else", "return", "break", "continue", "import", "extends", "implements", "interface", "enum", "native", "abstract", "synchronized", "volatile", "transient", "null", "true", "false"):
                safe_name = f"arg_{safe_name}"
            if safe_name in used_names:
                safe_name = f"{safe_name}_{idx}"
            used_names.add(safe_name)
            p_owned, p_jni, p_cat = map_type(ptype)
            if p_cat == "opaque":
                all_direct = False
            mapped_params.append((safe_name, ptype, p_owned, p_jni, p_cat))

        if all_direct:
            direct_count += 1
        else:
            opaque_count += 1

        # Build HostCommand variant
        fields = [f"        {sn}: {po}," for sn, _, po, _, _ in mapped_params]
        if ret_cat != "unit":
            fields.append(f"        reply: std::sync::mpsc::Sender<{ret_owned}>,")
        if fields:
            cmd_variants.append(f"    /// `{trait}::{method}` ({side}, {public})\n    /// `{sig}`\n    {variant} {{\n" + "\n".join(fields) + "\n    },")
        else:
            cmd_variants.append(f"    /// `{trait}::{method}` ({side}, {public})\n    /// `{sig}`\n    {variant},")

        # Build dispatcher arm
        pat_fields = [sn for sn, _, _, _, _ in mapped_params]
        if ret_cat != "unit":
            pat_fields.append("reply")
        pat = f"HostCommand::{variant} {{ " + ", ".join(pat_fields) + " }" if pat_fields else f"HostCommand::{variant}"

        # Wire real host.<method>(...) calls for clean direct ClientHost/ServerHost methods
        # plus Option<prim|String> and Result<prim|String, _> using handles codecs.
        params_direct = all(pcat != "opaque" for _, _, _, _, pcat in mapped_params)
        r_clean = ret.strip()
        opt_inner = None
        opt_any = False
        if r_clean.startswith("Option<") and r_clean.endswith(">"):
            inner = r_clean[7:-1].strip()
            if inner in ("bool", "i8", "i16", "i32", "i64", "u8", "u16", "u32", "u64", "f32", "f64", "usize", "isize", "String", "&str"):
                opt_inner = inner
            else:
                opt_any = True
        res_inner = None
        res_any = False
        if r_clean.startswith("Result<") and r_clean.endswith(">") and "," in r_clean:
            inner = r_clean[7:].split(",", 1)[0].strip()
            if inner in ("()", "bool", "i8", "i16", "i32", "i64", "u8", "u16", "u32", "u64", "f32", "f64", "usize", "isize", "String", "&str"):
                res_inner = inner
            else:
                res_any = True
        vec_inner = None
        vec_any = False
        if r_clean.startswith("Vec<") and r_clean.endswith(">"):
            inner = r_clean[4:-1].strip()
            if inner in ("bool", "i8", "i16", "i32", "i64", "u8", "u16", "u32", "u64", "f32", "f64", "usize", "isize", "String"):
                vec_inner = inner
            else:
                vec_any = True

        SUBTRAIT_GETTERS = {
            "Commands": ("ServerHost", "host.commands()"),
            "Levels": ("ServerHost", "host.levels()"),
            "Messages": ("ServerHost", "host.messages()"),
            "Players": ("ServerHost", "host.players()"),
            "Profiles": ("ServerHost", "host.profiles()"),
            "RuntimeLevels": ("ServerHost", "host.runtime_levels()"),
            "InstanceGroups": ("ClientHost", "host.instance_groups()"),
            "ClientSession": ("ClientHost", "host.client_session()"),
            "RenderAssets": ("ClientHost", "host.render_assets()"),
        }
        sub_receiver = SUBTRAIT_GETTERS.get(trait)
        receiver_expr = sub_receiver[1] if sub_receiver is not None else "host"
        id_params = [sn for sn, ptype, _, _, _ in mapped_params if ptype.strip() == "&Identifier"]
        params_direct_or_id = all(
            pcat != "opaque" or ptype.strip() == "&Identifier"
            for _, ptype, _, _, pcat in mapped_params
        )
        is_dyn_ret = "dyn " in r_clean
        can_wire = (
            (public in ("ClientHost", "ServerHost") or sub_receiver is not None)
            and "DrawContext" not in trait
            and params_direct_or_id
            and not is_dyn_ret
            and (
                (all_direct and "Result<" not in ret and "Option<" not in ret and "(" not in ret.replace("()", ""))
                or opt_inner is not None
                or opt_any
                or res_inner is not None
                or res_any
                or vec_inner is not None
                or vec_any
                or (ret_cat == "opaque")
            )
        )
        if can_wire:
            call_args = []
            for sn, ptype, po, pj, pcat in mapped_params:
                if ptype.strip() == "&str":
                    call_args.append(f"&{sn}")
                elif ptype.strip() == "&Identifier":
                    call_args.append(f"&mod_api::Identifier::parse(&{sn}).expect(\"invalid Identifier\")")
                else:
                    call_args.append(sn)
            call_expr = f"{receiver_expr}.{method}({', '.join(call_args)})"
            if opt_inner is not None:
                body = f"            let _ = reply.send(crate::handles::format_opt({call_expr}));"
            elif opt_any:
                # ClientExecutor has no Debug impl: hand Java the opaque handle
                # (it is Any + Send, so handles::insert keeps the real value).
                fmt = "format_handle_opt" if inner == "ClientExecutor" else "format_debug_opt"
                body = f"            let _ = reply.send(crate::handles::{fmt}({call_expr}));"
            elif res_inner == "()":
                body = f"            let _ = reply.send(match {call_expr} {{ Ok(()) => \"ok\".to_string(), Err(e) => format!(\"err:{{e:?}}\") }});"
            elif res_inner is not None:
                body = f"            let _ = reply.send(crate::handles::format_result({call_expr}));"
            elif res_any:
                body = f"            let _ = reply.send(crate::handles::format_debug_result({call_expr}));"
            elif vec_inner is not None or vec_any:
                body = f"            let _ = reply.send(crate::handles::format_debug_vec({call_expr}));"
            elif ret_cat == "unit":
                body = f"            {call_expr};"
            elif ret_cat == "string":
                body = f"            let _ = reply.send({call_expr}.to_string());"
            elif ret_cat == "opaque":
                body = f"            let _ = reply.send(format!(\"{{:?}}\", {call_expr}));"
            else:
                body = f"            let _ = reply.send({call_expr});"
            arm = f"        {pat} => {{\n{body}\n        }}"
        else:
            reply_stmt = (
                "let _ = reply.send(Default::default());"
                if ret_cat != "unit"
                else ""
            )
            arm = (
                f"        {pat} => {{\n"
                f"            // TODO: bind to real host.{method}(...) [{sig}]\n"
                f"            {reply_stmt}\n"
                f"        }}"
            )
        # Route by the receiver the arm actually needs: a sub-trait getter lives on
        # one host only (e.g. ClientSession is reached through ClientHost), so that
        # host decides which dispatcher runs the arm; direct methods fall back to
        # the record's public trait and side.
        if sub_receiver is not None:
            route_client = sub_receiver[0] == "ClientHost"
        elif public == "ClientHost":
            route_client = True
        elif public == "ServerHost":
            route_client = False
        else:
            route_client = side == "client"
        if route_client:
            client_arms.append(arm)
        else:
            server_arms.append(arm)

        # Build JNI stub
        jni_name = f"{java_prefix}_{jni_escape(variant[:1].lower() + variant[1:])}"
        jni_params = ["_env: *mut std::ffi::c_void", "_cls: *mut std::ffi::c_void"]
        init_fields = []
        for sn, _, po, pj, pcat in mapped_params:
            if pcat == "prim":
                jni_params.append(f"{sn}: {pj}")
                if po == "bool":
                    init_fields.append(f"{sn}: {sn} != 0")
                else:
                    init_fields.append(f"{sn}: {sn} as {po}")
            else:
                jni_params.append(f"{sn}: *mut std::ffi::c_void")
                init_fields.append(f"{sn}: crate::jni::jstring_to_string(_env, {sn})")

        if ret_cat == "unit":
            ret_sig = ""
            send_block = ""
        else:
            ret_sig = f" -> {ret_jni}"
            init_fields.append("reply: __dust_tx")
            if ret_cat == "prim":
                if ret_owned == "bool":
                    send_block = f"    let res = __dust_rx.recv().unwrap_or_default();\n    if res {{ 1 }} else {{ 0 }}\n"
                else:
                    send_block = f"    let res = __dust_rx.recv().unwrap_or_default();\n    res as {ret_jni}\n"
            else:
                send_block = "    let res = __dust_rx.recv().unwrap_or_default();\n    crate::jni::string_to_jstring(_env, &res)\n"

        jni_ret_type = ret_sig if ret_cat != "string" and ret_cat != "opaque" else " -> *mut std::ffi::c_void"
        if ret_cat == "unit":
            jni_ret_type = ""

        tx_rx = "    let (__dust_tx, __dust_rx) = std::sync::mpsc::channel();\n" if ret_cat != "unit" else ""
        struct_init = "{ " + ", ".join(init_fields) + " }" if init_fields else ""
        jni_fns.append(
            f"/// `{trait}::{method}` ({side})\n"
            f"#[unsafe(no_mangle)]\n"
            f"pub extern \"system\" fn {jni_name}({', '.join(jni_params)}){jni_ret_type} {{\n"
            f"{tx_rx}"
            f"    crate::commands::{'enqueue_client' if route_client else 'enqueue_server'}(crate::generated::commands_gen::HostCommand::{variant} {struct_init});\n"
            f"{send_block}"
            f"}}"
        )

        # Build matching Java native declaration
        java_type_map = {
            "jboolean": "boolean",
            "jbyte": "byte",
            "jshort": "short",
            "jint": "int",
            "jlong": "long",
            "jfloat": "float",
            "jdouble": "double",
            "jstring": "String",
            "()": "void",
        }
        j_method_name = variant[:1].lower() + variant[1:]
        j_params = [f"{java_type_map.get(pj, 'String')} {sn}" for sn, _, _, pj, _ in mapped_params]
        j_ret = java_type_map.get(ret_jni, "String")
        java_methods.append(
            f"    /** `{trait}::{method}` ({side}) */\n"
            f"    public static native {j_ret} {j_method_name}({', '.join(j_params)});"
        )

    commands_path = os.path.join(args.out, "commands_gen.rs")
    with open(commands_path, "w", encoding="utf-8") as f:
        f.write("// AUTO-GENERATED by tools/gen_dust_host.py — do not edit by hand.\n")
        f.write(f"// Total host methods: {len(hosts)}\n")
        f.write(f"// Direct primitive/string signatures: {direct_count}\n")
        f.write(f"// Complex/opaque signatures (JSON/handle bridge): {opaque_count}\n\n")
        f.write("#[derive(Debug)]\n")
        f.write("#[allow(dead_code)]\n")
        f.write("pub enum HostCommand {\n")
        f.write("\n".join(cmd_variants))
        f.write("\n}\n\n")
        f.write("/// Dispatch server/both host commands during `server_tick`.\n")
        f.write("#[allow(unused_variables)]\n")
        f.write("pub fn dispatch_server(cmd: HostCommand, host: &mut dyn mod_api::ServerHost) {\n")
        f.write("    match cmd {\n")
        f.write("\n".join(server_arms))
        f.write("\n        _ => {}\n")
        f.write("    }\n")
        f.write("}\n\n")
        f.write("/// Dispatch client-only host commands on the client thread.\n")
        f.write("#[allow(unused_variables)]\n")
        f.write("pub fn dispatch_client(cmd: HostCommand, host: &mut dyn mod_api::ClientHost) {\n")
        f.write("    match cmd {\n")
        f.write("\n".join(client_arms))
        f.write("\n        _ => {}\n")
        f.write("    }\n")
        f.write("}\n")

    jni_path = os.path.join(args.out, "jni_gen.rs")
    with open(jni_path, "w", encoding="utf-8") as f:
        f.write("// AUTO-GENERATED by tools/gen_dust_host.py — do not edit by hand.\n")
        f.write(f"// Total JNI stubs: {len(jni_fns)}\n\n")
        f.write("#[allow(non_camel_case_types)] type jboolean = u8;\n")
        f.write("#[allow(non_camel_case_types)] type jbyte = i8;\n")
        f.write("#[allow(non_camel_case_types)] type jshort = i16;\n")
        f.write("#[allow(non_camel_case_types)] type jint = i32;\n")
        f.write("#[allow(non_camel_case_types)] type jlong = i64;\n")
        f.write("#[allow(non_camel_case_types)] type jfloat = f32;\n")
        f.write("#[allow(non_camel_case_types)] type jdouble = f64;\n\n")
        f.write("#[allow(non_snake_case, unused_variables)]\n")
        f.write("\n\n".join(jni_fns))
        f.write("\n")

    report_path = os.path.join(args.out, "report.txt")
    with open(report_path, "w", encoding="utf-8") as f:
        f.write(f"Total host methods: {len(hosts)}\n")
        f.write(f"Direct (prim/string/unit): {direct_count}\n")
        f.write(f"Opaque (complex/trait-obj): {opaque_count}\n")
        f.write(f"By side: {dict(by_side)}\n")
        f.write(f"By public trait: {dict(by_public)}\n")
        f.write(f"Server dispatcher arms: {len(server_arms)}\n")
        f.write(f"Client dispatcher arms: {len(client_arms)}\n")

    java_path = os.path.join(args.out, "HostGenerated.java")
    with open(java_path, "w", encoding="utf-8") as f:
        f.write("// AUTO-GENERATED by tools/gen_dust_host.py — do not edit by hand.\n")
        f.write("package io.stainedust.api;\n\n")
        f.write("/**\n")
        f.write(f" * Generated JNI bindings for all {len(java_methods)} Sunrise host methods.\n")
        f.write(" * Matches the native symbols exported by `dust_bridge/src/generated/jni_gen.rs`.\n")
        f.write(" */\n")
        f.write("public final class HostGenerated {\n")
        f.write("    private HostGenerated() {}\n\n")
        f.write("\n\n".join(java_methods))
        f.write("\n}\n")

    mod_path = os.path.join(args.out, "mod.rs")
    with open(mod_path, "w", encoding="utf-8") as f:
        f.write("// AUTO-GENERATED by tools/gen_dust_host.py\n")
        f.write("pub mod commands_gen;\n")
        f.write("pub mod jni_gen;\n")

    print(f"Generated {len(hosts)} host commands -> {commands_path}")
    print(f"Generated {len(jni_fns)} JNI stubs -> {jni_path}")
    print(f"Generated {len(java_methods)} Java native methods -> {java_path}")
    print(f"Report -> {report_path}")


if __name__ == "__main__":
    main()
