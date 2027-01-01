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


# ---------------------------------------------------------------------------
# Wire rules: Java sends every non-primitive as a string, so each HostCommand
# String field is parsed back into the value the host method takes, and each
# return value is formatted into the string the JNI stub hands to Java.
# Handles (refs, BlockState, ItemStack) ride as the decimal id `handles.rs`
# stored the value under; positions ride as "x,y,z".
# ---------------------------------------------------------------------------

PRIMS = frozenset(
    {"bool", "i8", "i16", "i32", "i64", "u8", "u16", "u32", "u64", "usize", "f32", "f64"}
)
REF_RE = re.compile(r"^[A-Z][A-Za-z0-9]*Ref$")
ARR_RE = re.compile(r"^\[([A-Za-z0-9_]+);\s*(\d+)\]$")
# Detecta &mut dyn FnMut(...) e extrai os tipos de argumento.
CB_FNMUT_RE = re.compile(
    r"&mut\s+dyn\s+(?:for<'[^']*>\s*)?FnMut\(([^)]*)\)"
)
# Handle-backed return types with no Debug impl of their own.
HANDLE_RET = frozenset({"ClientExecutor"})
# Inner shapes no string rule exists for (trait objects, closures, channels):
# those arms stay TODO rather than emit code that cannot compile.
UNSAFE_INNER = ("dyn", "FnMut", "FnOnce", "Fn(", "Sender", "&mut", "for<")
# Return types that don't implement Debug: `format!("{:?}", ...)` fails for them.
# These arms stay TODO until a proper string rule is defined.
NO_DEBUG_RET = frozenset({"LoadedMods", "AttachmentReadScope", "AttachmentReadScope<'_>"})
# Methods that exist in the catalog but aren't accessible through the host
# trait in the generated code (cause E0599). Kept as TODO until the wire
# format/receiver is sorted out.
EXCLUDE_METHODS = frozenset({
    ("EntitiesServerHost", "experience_orb_count"),
    ("EntitiesServerHost", "experience_orb_age"),
    ("EntitiesServerHost", "entity_residency"),
})
# Service traits reached through a getter on one host instead of `host` itself.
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


def load_valid_methods(traits_path: str | None) -> set[tuple[str, str]]:
    """Lê mod_api_generated_host.rs e mod_api_host_areas.rs e retorna o
    conjunto de (trait, method) que realmente existem, para não gerar arms
    que não compilam (E0599)."""
    if traits_path is None:
        return set()
    import glob, os
    directory = os.path.dirname(os.path.abspath(traits_path))
    paths = glob.glob(os.path.join(directory, "mod_api*.rs")) + glob.glob(
        os.path.join(directory, "mod_api_host_areas.rs")
    )
    valid = set()
    for path in paths:
        try:
            s = open(path, encoding="utf-8").read()
        except OSError:
            continue
        i = 0
        n = len(s)
        while True:
            m = re.search(r"pub trait (\w+):", s[i:])
            if not m:
                break
            trait = m.group(1)
            start = i + m.end()
            brace = s.find("{", start)
            if brace < 0:
                i = start
                continue
            depth = 1
            j = brace + 1
            while j < n and depth > 0:
                if s[j] == "{":
                    depth += 1
                elif s[j] == "}":
                    depth -= 1
                j += 1
            body = s[brace + 1 : j - 1]
            for mm in re.finditer(r"\bfn (\w+)\s*\(", body):
                valid.add((trait, mm.group(1)))
            i = j
    return valid


def norm_sig(sig: str) -> str:
    return " ".join(sig.split())


def sig_is_single_fn(sig: str) -> bool:
    """A catalog `sig` may bleed into the next item's docs; only a clean,
    single `fn` line parses into trustworthy params and return type."""
    n = norm_sig(sig)
    return n.startswith("fn ") and "///" not in n and len(re.findall(r"\bfn\s", n)) == 1


def receiver_self(sig: str):
    m = re.match(r"fn\s+\w+\s*\(\s*(&mut self|&self|self)\b", norm_sig(sig))
    return m.group(1) if m else None


def split_top_level(s: str):
    parts, depth, buf = [], 0, []
    for ch in s:
        if ch in "<([":
            depth += 1
            buf.append(ch)
        elif ch in ">)]":
            depth = max(0, depth - 1)
            buf.append(ch)
        elif ch == "," and depth == 0:
            parts.append("".join(buf).strip())
            buf = []
        else:
            buf.append(ch)
    tail = "".join(buf).strip()
    if tail:
        parts.append(tail)
    return parts


def is_handle_type(t: str) -> bool:
    """Types stored in `handles.rs` and passed back as a decimal id string."""
    return bool(REF_RE.match(t)) or t in ("BlockState", "ItemStack")


def param_conv(ptype: str, sn: str):
    """(statements before the call, expression) for one command field, or None
    when no Java string format exists for the type (the arm stays TODO)."""
    t = ptype.strip()
    if t in PRIMS:
        return [], sn
    if t == "&str":
        return [], f"&{sn}"
    if t == "String":
        return [], sn
    if t == "&Identifier":
        return [], f"&mod_api::Identifier::parse(&{sn}).expect(\"invalid Identifier\")"
    if t == "&[u8]":
        return [], f"{sn}.as_bytes()"
    if t == "u128":
        return [], f"{sn}.parse::<u128>().expect(\"invalid u128\")"
    if is_handle_type(t):
        return [], f"crate::handles::parse_ref::<mod_api::{t}>(&{sn}).expect(\"unknown handle\")"
    if t == "&ItemStack":
        v = f"__p_{sn}"
        return (
            [f"let {v} = crate::handles::parse_ref::<mod_api::ItemStack>(&{sn}).expect(\"unknown handle\");"],
            f"&{v}",
        )
    m = ARR_RE.match(t)
    if m and m.group(1) in PRIMS:
        return [], f"crate::handles::parse_arr::<{m.group(1)}, {m.group(2)}>(&{sn}).expect(\"invalid array\")"
    if t.startswith("Option<") and t.endswith(">"):
        inner = t[7:-1].strip()
        if is_handle_type(inner):
            return [], f"crate::handles::parse_opt_ref::<mod_api::{inner}>(&{sn})"
        if inner == "&ItemStack":
            v = f"__p_{sn}"
            return (
                [f"let {v} = crate::handles::parse_opt_ref::<mod_api::ItemStack>(&{sn});"],
                f"{v}.as_ref()",
            )
        if inner == "&Identifier":
            v = f"__p_{sn}"
            return (
                [f"let {v} = if {sn}.is_empty() {{ None }} else {{ Some(mod_api::Identifier::parse(&{sn}).expect(\"invalid Identifier\")) }};"],
                f"{v}.as_ref()",
            )
        if inner in ("bool", "i32", "i64", "f32", "f64"):
            return [], f"crate::handles::parse_opt_{inner}(&{sn})"
        if inner in PRIMS:
            return [], f"(if {sn}.is_empty() {{ None }} else {{ Some({sn}.parse().expect(\"invalid {inner}\")) }})"
        if inner == "&str":
            return [], f"(if {sn}.is_empty() {{ None }} else {{ Some({sn}.as_str()) }})"
        if inner == "String":
            return [], f"(if {sn}.is_empty() {{ None }} else {{ Some({sn}.clone()) }})"
        return None
    return None


# ---------------------------------------------------------------------------
# Callback (FnMut) support: Java passes a u64 handle; Rust builds a closure
# that serialises arguments to JSON and invokes the Java listener via
# crate::jni::invoke_callback(handle, json).
# ---------------------------------------------------------------------------

def is_callback_type(t: str) -> bool:
    return bool(CB_FNMUT_RE.search(t))


def callback_arg_types(t: str) -> list[str]:
    """Extrai os tipos de argumento de &mut dyn FnMut(A, B) -> R.

    Remove lifetimes, referências e qualificadores de mutabilidade.
    Tipos builtin (str, u128, etc.) não são qualificados com mod_api::.
    """
    m = CB_FNMUT_RE.search(t)
    if not m:
        return []
    args_str = m.group(1)
    parts = split_top_level(args_str)
    result = []
    for p in parts:
        p = p.strip()
        # Remove lifetime params: <'a>, <'loan>, etc.
        p = re.sub(r"<[^>]*>", "", p)
        # Remove &, &mut, mut, &'a
        p = p.replace("&mut ", "").replace("& ", "").replace("mut ", "")
        p = re.sub(r"&'[a-z]+\s*", "", p)
        p = p.replace("&", "")
        p = p.strip()
        if p:
            result.append(p)
    return result


def callback_ret_type(t: str) -> str:
    """Extrai o tipo de retorno do FnMut, ou '()' se não houver."""
    m = re.search(r"->\s*(.+)", t)
    if m:
        ret = m.group(1).strip()
        # Remover vírgula ou parêntese final sobrante da assinatura
        ret = ret.rstrip(",)")
        return ret
    return "()"


# Types that are Rust builtins and must NOT be qualified with mod_api::.
CALLBACK_BUILTIN = frozenset(
    {"str", "String", "bool", "char", "u8", "u16", "u32", "u64", "u128",
     "i8", "i16", "i32", "i64", "i128", "f32", "f64", "usize", "isize"}
)


def callback_param_conv(ptype: str, sn: str, handle_var: str = "callback_handle"):
    """Para um parâmetro FnMut, retorna (pre_lines, call_arg).

    pre_lines cria um closure Rust que serializa os argumentos em JSON e
    chama invoke_callback. call_arg é `&mut __cb_{sn}` para passar ao host.
    """
    arg_types = callback_arg_types(ptype)
    ret_ty = callback_ret_type(ptype)
    cb_name = f"__cb_{sn}"

    # Declaração dos argumentos do closure com tipos qualificados.
    arg_decls = []
    for i, at in enumerate(arg_types):
        if at in CALLBACK_BUILTIN:
            q = at
        elif is_handle_type(at):
            q = f"mod_api::{at}"
        else:
            q = f"mod_api::{at}"
        arg_decls.append(f"arg{i}: {q}")
    arg_decl_str = ", ".join(arg_decls)

    # Serialização de cada argumento para JSON: cada s{i} = "chave":valor.
    serialise_lines = []
    for i, at in enumerate(arg_types):
        var = f"arg{i}"
        key = at.lower()
        if is_handle_type(at):
            serialise_lines.append(
                f'let s{i} = format!("{{\\\"{key}\\\":\\\"{var}\\\"}}");'
            )
        elif at in PRIMS:
            serialise_lines.append(
                f'let s{i} = format!("{{\\\"{key}\\\":{{}}}}", {var});'
            )
        elif at == "&str":
            serialise_lines.append(
                f'let s{i} = format!("{{\\\"str\\\":\\\"{var}\\\"}}");'
            )
        elif at == "String":
            serialise_lines.append(
                f'let s{i} = format!("{{\\\"str\\\":\\\"{var}\\\"}}");'
            )
        elif at == "str":
            serialise_lines.append(
                f'let s{i} = format!("{{\\\"str\\\":\\\"{{}}\\\"}}", {var});'
            )
        elif at == "[i32; 3]" or at == "[f64; 3]":
            serialise_lines.append(
                f'let s{i} = format!("{{\\\"pos\\\":[{var}[0],{var}[1],{var}[2]]}}");'
            )
        elif at == "[i32; 2]" or at == "[f64; 2]":
            serialise_lines.append(
                f'let s{i} = format!("{{\\\"pos\\\":[{var}[0],{var}[1]]}}");'
            )
        elif at == "bool":
            serialise_lines.append(
                f'let s{i} = format!("{{\\\"bool\\\":{var}}}");'
            )
        else:
            serialise_lines.append(
                'let s' + str(i) + ' = format!("{\\\"' + key + '\\\":{' + var + ':?}}");'
            )

    # Junta todos os pares "chave":valor entre chaves.
    json_parts = ", ".join(f's{i}' for i in range(len(arg_types)))
    if not json_parts:
        json_expr = '"{}"'
    else:
        # Rust: format!("{{{}}}", s0) imprime { + s0 + }.
        json_expr = 'format!("{{{}}}", ' + json_parts + ')'

    # O closure captura `handle_var` (u64) do escopo externo.
    pre = [
        f"let {cb_name} = |{arg_decl_str}| -> {ret_ty} {{",
    ]
    pre.extend(f"        {l}" for l in serialise_lines)
    pre.append(f"        let _json = {json_expr};")
    pre.append(f"        crate::jni::invoke_callback({handle_var}, &_json)")
    pre.append("    };")
    return pre, f"&mut {cb_name}"


def ret_stmts(ret: str, call: str):
    """Statements (indentation added by the caller) that send `call`'s value on
    the reply channel, or None when the return shape has no string rule."""
    t = ret.strip()
    # Return types that don't implement Debug: format!("{:?}", ...) fails.
    # Extract the innermost type from Option<>/Result<>/Vec<> wrappers.
    base = t
    for wrapper in ("Option<", "Result<", "Vec<"):
        if base.startswith(wrapper) and base.endswith(">"):
            parts = split_top_level(base[len(wrapper):-1])
            base = parts[0] if parts else base
            break
    if base in NO_DEBUG_RET:
        return None
    if t == "()":
        return [f"{call};"]
    if t in PRIMS:
        return [f"let _ = reply.send({call});"]
    if t in ("String", "&str", "&'static str"):
        return [f"let _ = reply.send({call}.to_string());"]
    if any(b in t for b in UNSAFE_INNER):
        return None
    if t.startswith("Option<") and t.endswith(">"):
        inner = t[7:-1].strip()
        if inner in PRIMS or inner in ("String", "&str", "&'static str", "Identifier"):
            return [f"let _ = reply.send(crate::handles::format_opt({call}));"]
        if is_handle_type(inner) or inner in HANDLE_RET:
            return [f"let _ = reply.send(crate::handles::format_handle_opt({call}));"]
        m = ARR_RE.match(inner)
        if m and m.group(1) in PRIMS:
            return [f"let _ = reply.send(crate::handles::format_opt_arr({call}));"]
        return [f"let _ = reply.send(crate::handles::format_debug_opt({call}));"]
    if t.startswith("Result<") and t.endswith(">"):
        parts = split_top_level(t[7:-1])
        if len(parts) != 2:
            return None
        ok, err = parts
        if any(b in err for b in UNSAFE_INNER):
            return None
        if ok == "()":
            return [
                f"let _ = reply.send(match {call} {{ Ok(()) => \"ok\".to_string(), Err(e) => format!(\"err:{{e:?}}\") }});"
            ]
        if ok in PRIMS or ok in ("String", "&str", "&'static str"):
            return [f"let _ = reply.send(crate::handles::format_result({call}));"]
        if is_handle_type(ok):
            return [f"let _ = reply.send(crate::handles::format_handle_result({call}));"]
        if ok.startswith("Option<") and ok.endswith(">") and is_handle_type(ok[7:-1].strip()):
            return [f"let _ = reply.send(crate::handles::format_handle_result_opt({call}));"]
        return [f"let _ = reply.send(crate::handles::format_debug_result({call}));"]
    if t.startswith("Vec<") and t.endswith(">"):
        if is_handle_type(t[4:-1].strip()):
            return [f"let _ = reply.send(crate::handles::format_handle_vec({call}));"]
        return [f"let _ = reply.send(crate::handles::format_debug_vec({call}));"]
    if is_handle_type(t):
        return [f"let _ = reply.send(crate::handles::insert({call}).to_string());"]
    return [f"let _ = reply.send(format!(\"{{:?}}\", {call}));"]


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--map", required=True, help="Path to sunrise-*.map.jsonl")
    ap.add_argument("--out", required=True, help="Output directory for generated files")
    ap.add_argument("--java-pkg", default="io/stainedust/api/HostGenerated", help="JNI class path")
    ap.add_argument("--traits-file", default=None, help="Path to mod_api_generated_host.rs to validate method existence")
    args = ap.parse_args()

    valid_methods = load_valid_methods(args.traits_file)

    os.makedirs(args.out, exist_ok=True)

    hosts = []
    area_of = {}  # area trait -> which host trait exposes it as a supertrait
    with open(args.map, "r", encoding="utf-8") as f:
        for line in f:
            line = line.strip()
            if not line:
                continue
            obj = json.loads(line)
            if obj.get("k") == "host":
                hosts.append(obj)
            elif obj.get("k") == "host_trait":
                for area in obj.get("areas", []):
                    area_of[area] = obj.get("trait")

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
            if is_callback_type(ptype):
                # Callback: Java passa u64 handle; Rust constrói closure que
                # invoca via JNI reverso.
                p_owned = "u64"
                p_jni = "jlong"
                p_cat = "callback"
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

        # ---- wire the arm to the real host --------------------------------
        # The receiver decides how the arm reaches the method: a host area
        # trait sits on `host`, a service trait behind a getter, and a backend
        # bundle behind backend_of/backend_mut_of/client_backend_mut_of.
        single_fn = sig_is_single_fn(sig)
        recv_self = receiver_self(sig) if single_fn else None
        area = area_of.get(trait)
        sub_receiver = SUBTRAIT_GETTERS.get(trait)
        if sub_receiver is not None:
            recv_kind, recv_expr = "direct", sub_receiver[1]
        elif area is not None:
            recv_kind, recv_expr = "direct", "host"
        elif trait.endswith("ClientBackendMut") and recv_self == "&mut self":
            recv_kind, recv_expr = "client_mut", None
        elif trait.endswith("BackendMut") and recv_self == "&mut self":
            recv_kind, recv_expr = "server_mut", None
        elif trait.endswith("Backend") and recv_self == "&self":
            recv_kind, recv_expr = "backend", None
        elif trait.endswith("Backend") and recv_self == "&mut self":
            # the write twin `XBackendMut` carries it in the mutable bundle
            recv_kind, recv_expr = "server_mut", None
        else:
            recv_kind, recv_expr = None, None

        # Java sends every non-primitive as a string: parse each field back.
        pre_lines = []
        call_args = []
        params_ok = single_fn
        if params_ok:
            for sn, ptype, _, _, pcat in mapped_params:
                if pcat == "callback":
                    conv = callback_param_conv(ptype, sn, handle_var=sn)
                else:
                    conv = param_conv(ptype, sn)
                if conv is None:
                    params_ok = False
                    break
                pre, expr = conv
                pre_lines.extend(pre)
                call_args.append(expr)
        ret_ok = ret_stmts(ret, "x") is not None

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
        # The accessor has to exist on the host that dispatcher holds.
        route_ok = True
        if recv_kind == "direct" and area == "ServerHost" and route_client:
            route_ok = False
        if recv_kind == "direct" and area == "ClientHost" and not route_client:
            route_ok = False
        if recv_kind == "server_mut" and route_client:
            route_ok = False
        if recv_kind == "client_mut" and not route_client:
            route_ok = False

        can_wire = (
            recv_kind is not None
            and params_ok
            and ret_ok
            and route_ok
            and (trait, method) not in EXCLUDE_METHODS
        )
        if can_wire:
            call_recv = recv_expr if recv_kind == "direct" else "__b"
            call = f"{call_recv}.{method}({', '.join(call_args)})"
            stmts = ret_stmts(ret, call)
            if recv_kind == "direct":
                body_lines = ["            " + s for s in pre_lines + stmts]
            else:
                accessor = {
                    "backend": "mod_api::backend_of(&*host)",
                    "server_mut": "mod_api::backend_mut_of(host)",
                    "client_mut": "mod_api::client_backend_mut_of(host)",
                }[recv_kind]
                body_lines = ["            " + s for s in pre_lines]
                body_lines.append(f"            if let Some(__b) = {accessor} {{")
                body_lines += ["                " + s for s in stmts]
                if ret.strip() == "()":
                    body_lines.append("            }")
                else:
                    body_lines.append("            } else {")
                    body_lines.append("                let _ = reply.send(Default::default());")
                    body_lines.append("            }")
            arm = "        " + pat + " => {\n" + "\n".join(body_lines) + "\n        }"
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
            elif pcat == "callback":
                jni_params.append(f"{sn}: jlong")
                init_fields.append(f"{sn}: {sn} as u64")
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
