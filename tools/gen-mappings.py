#!/usr/bin/env python3
"""Gera o mappings do Sunrise (JSONL endereçavel por linha) a partir das fontes reais.

Fontes (todas offline, dentro do SDK pinado 8eb271b3):
  * crates/sunrise-mod-vocab/src/hooks/*.rs   -> registros `hook` (metadados verificados)
  * <target>/.../sunrise-mod-vocab-*/out/mod_api_generated.rs -> registros `event`
  * crates/sunrise-mod-vocab/src/host/*.rs    -> registros `host`
  * crates/sunrise-mod-api/src/parts/*.rs     -> registros `part`
  * SUNRISE-DEV-MAPPINGS.json (dump rustdoc)  -> registros de simbolos (type/fn/variant/...)
  * curadoria deste arquivo                   -> manifest, package, recipe, pitfall, example

Uso:
  python3 gen-mappings.py            # gera sunrise-<pin>.map.jsonl
  python3 gen-mappings.py --check    # so valida o arquivo existente
"""
from __future__ import annotations

import glob
import hashlib
import json
import os
import re
import sys
from pathlib import Path

SDK = Path(os.environ.get("SUNRISE_SDK", "."))
OUT_DIR = Path(os.environ.get("SUNRISE_MAPPINGS_OUT_DIR", "."))
DUMP = Path(os.environ.get("SUNRISE_DEV_MAPPINGS", OUT_DIR / "SUNRISE-DEV-MAPPINGS.json"))
PIN = os.environ.get("SUNRISE_PIN", "8eb271b31629aa7941618596b70ca93fc576fcb5")
RUSTC = os.environ.get("SUNRISE_RUSTC", "1.96.0")
FORMAT_VERSION = 2
OUT = Path(os.environ.get("SUNRISE_MAPPINGS_OUT", OUT_DIR / f"sunrise-{PIN[:8]}.map.jsonl"))
CACHE = Path(os.environ.get("SUNRISE_CACHE", "."))


# ---------------------------------------------------------------- utilitarios

def pascal(name: str) -> str:
    return "".join(p[:1].upper() + p[1:] for p in name.split("_") if p)


def clean_doc(lines: list[str]) -> str:
    out = []
    for line in lines:
        text = line.strip()
        if text.startswith("///"):
            out.append(text[3:].strip())
    text = " ".join(part for part in out if part)
    return re.sub(r"\s+", " ", text).strip()


def attr_value(block: str, key: str) -> str | None:
    m = re.search(rf'\b{re.escape(key)}\s*=\s*"([^"]*)"', block)
    if m:
        return m.group(1)
    m = re.search(rf"\b{re.escape(key)}\s*=\s*([A-Za-z0-9_:]+)", block)
    return m.group(1) if m else None


def split_params(text: str) -> list[tuple[str, str]]:
    parts, depth, cur = [], 0, ""
    for ch in text:
        if ch in "(<[": depth += 1
        elif ch in ")>]": depth -= 1
        if ch == "," and depth == 0:
            parts.append(cur); cur = ""
        else:
            cur += ch
    if cur.strip():
        parts.append(cur)
    out = []
    for part in parts:
        part = re.sub(r"\s+", " ", part).strip()
        if not part:
            continue
        if ":" in part:
            name, ty = part.split(":", 1)
            out.append((name.strip(), ty.strip()))
        else:
            out.append((part, ""))
    return out


def norm_sig(text: str) -> str:
    text = re.sub(r"\s+", " ", text).strip()
    text = text.replace("& 'a mut", "&mut").replace("& 'a", "&")
    return text


# --------------------------------------------------------------------- hooks

HOOK_FILES = sorted((SDK / "crates/sunrise-mod-vocab/src/hooks").glob("*.rs"))


def parse_hooks() -> list[dict]:
    hooks = []
    for path in HOOK_FILES:
        lines = path.read_text(errors="replace").splitlines()
        prelude: list[str] = []
        i = 0
        while i < len(lines):
            line = lines[i]
            if re.match(r"^    (?:pub )?fn ", line):
                sig_lines = [line]
                while i < len(lines) and not re.search(r"\)\s*;\s*$", sig_lines[-1]):
                    i += 1
                    if i >= len(lines):
                        break
                    sig_lines.append(lines[i])
                block = "\n".join(prelude)
                sig = norm_sig(" ".join(s.strip() for s in sig_lines))
                m = re.search(r"fn (\w+)\s*\((.*)\)\s*;", sig)
                if not m:
                    prelude = []
                    i += 1
                    continue
                name, params_text = m.group(1), m.group(2)
                notes = None
                nm = re.search(r'#\[notes\s*=\s*r#"(.*?)"#\]', block, re.S)
                if nm:
                    notes = re.sub(r"\s+", " ", nm.group(1)).strip()
                hook = {
                    "id": f"hook:{name}",
                    "k": "hook",
                    "name": name,
                    "sig": sig,
                    "side": attr_value(block, "side") or "both",
                    "contract": attr_value(block, "contract") or "listen",
                    "dispatch": attr_value(block, "dispatch"),
                    "receiver": attr_value(block, "receiver"),
                    "cancellable": (attr_value(block, "cancellable") == "true"),
                    "out": attr_value(block, "out"),
                    "scope": attr_value(block, "scope"),
                    "part": attr_value(block, "part"),
                    "context": attr_value(block, "context"),
                    "owner": attr_value(block, "owner"),
                    "target": attr_value(block, "target"),
                    "version": int(attr_value(block, "version") or 0),
                    "neoforge": attr_value(block, "neoforge"),
                    "params": [{"name": n, "ty": t} for n, t in split_params(params_text)],
                    "event": None,
                    "doc": clean_doc(prelude),
                    "notes": notes,
                    "file": path.name,
                }
                hook = {key: val for key, val in hook.items() if val not in (None, [], "")}
                hooks.append(hook)
                prelude = []
            elif line.startswith("pub trait Hooks"):
                prelude = []
            else:
                prelude.append(line)
            i += 1
    return hooks


# -------------------------------------------------------------------- events

def generated_file(pattern: str) -> Path | None:
    candidates = glob.glob(str(CACHE / "local-build/target/release/build" / pattern))
    if not candidates:
        return None
    return Path(max(candidates, key=lambda p: os.path.getmtime(p)))


def parse_events() -> dict[str, dict]:
    path = generated_file("sunrise-mod-vocab-*/out/mod_api_generated.rs")
    if not path:
        return {}
    text = path.read_text(errors="replace")
    events = {}
    for m in re.finditer(r"pub struct (\w+Event)<'a> \{(.*?)\n\}", text, re.S):
        name, body = m.group(1), m.group(2)
        fields = []
        for fm in re.finditer(r"pub (\w+)\s*:\s*([^,]+),", body):
            ty = re.sub(r"\s+", " ", fm.group(2)).strip()
            fields.append({"name": fm.group(1), "ty": ty,
                           "mut": ("& 'a mut" in ty) or ("&mut" in ty)})
        events[name] = {
            "id": f"event:{name}",
            "k": "event",
            "type": name,
            "non_exhaustive": True,
            "fields": fields,
            "doc": f"O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.",
        }
    return events


# --------------------------------------------------------------------- hosts

def parse_hosts() -> list[dict]:
    hosts = []
    for path in sorted((SDK / "crates/sunrise-mod-vocab/src/host").glob("*.rs")):
        lines = path.read_text(errors="replace").splitlines()
        area = path.stem
        trait = None
        doc: list[str] = []
        attrs: list[str] = []
        i = 0
        while i < len(lines):
            line = lines[i]
            tm = re.match(r"pub trait (\w+)", line)
            if tm:
                trait = tm.group(1)
                doc, attrs = [], []
                i += 1
                continue
            if trait and re.match(r"^    fn ", line):
                sig_lines = [line]
                while i < len(lines) and not re.search(r"\)\s*(?:->[^;{]+)?[;{]\s*$", sig_lines[-1]):
                    i += 1
                    if i >= len(lines):
                        break
                    sig_lines.append(lines[i])
                block = "\n".join(doc + attrs)
                sig = norm_sig(" ".join(s.strip() for s in sig_lines))
                sig = re.sub(r"\s*\{\s*$", ";", sig)
                m = re.search(r"fn (\w+)", sig)
                if m:
                    side = "server"
                    if "Side: client." in block:
                        side = "client"
                    elif "Side: both." in block:
                        side = "both"
                    hosts.append({
                        "id": f"host:{trait}.{m.group(1)}",
                        "k": "host",
                        "trait": trait,
                        "method": m.group(1),
                        "side": side,
                        "server_only": "#[server_only]" in block,
                        "sig": sig,
                        "area": area,
                        "doc": clean_doc(doc),
                    })
                doc, attrs = [], []
            elif trait and line.strip().startswith("#["):
                attrs.append(line)
            elif trait and line.strip().startswith("///"):
                doc.append(line)
            i += 1
    return hosts


# --------------------------------------------------------------------- parts

def generated_dir() -> Path | None:
    path = generated_file("sunrise-mod-vocab-*/out/mod_api_generated_host.rs")
    return path.parent if path else None


def parse_generated_traits(hook_names: set[str]) -> tuple[dict, list[dict]]:
    """Le do codigo gerado as assinaturas REAIS que o mod implementa.

    O declaracao em hooks/*.rs e o evento; o trait gerado (`Hooks` ou `BlockPart`...)
    e o que o compilador cobra. Guardamos as duas coisas.
    """
    path = generated_file("sunrise-mod-vocab-*/out/mod_api_generated.rs")
    if not path:
        return {}, []
    text = path.read_text(errors="replace")
    methods: dict[str, dict] = {}
    parts: list[dict] = []
    for tm in re.finditer(r"pub trait (\w+)\b[^{]*\{", text):
        trait = tm.group(1)
        if trait != "Hooks" and not trait.endswith("Part"):
            continue
        start = tm.end()
        end = text.find("\n}", start)
        body = text[start:end if end != -1 else start + 80000]
        part_methods, part_docs, doc = [], [], []
        for line in body.splitlines():
            stripped = line.strip()
            if stripped.startswith("///"):
                doc.append(stripped[3:].strip())
                continue
            mm = re.search(r"fn (\w+)\(&self(?:,\s*([^)]*))?\)\s*(?:->\s*([^ {;]+))?\s*[;{]", stripped)
            if not mm:
                if stripped and not stripped.startswith("#["):
                    doc = []
                continue
            name, params, ret = mm.group(1), mm.group(2) or "", mm.group(3)
            if name in ("subscribed", "listeners") or name.endswith("_subscribed"):
                doc = []
                continue
            if name not in hook_names:
                doc = []
                continue
            sig = f"fn {name}(&self"
            if params:
                sig += f", {params}"
            sig += ")"
            if ret:
                sig += f" -> {ret.strip()}"
            sig += ";"
            sig = re.sub(r"\s+", " ", sig)
            host_arg = None
            for piece in split_params(params):
                pname, pty = piece
                if "dyn " in pty and pty.endswith("Host"):
                    host_arg = f"{pname}: {pty}"
                    break
            methods[name] = {"sig": sig, "owner_trait": trait, "host_arg": host_arg}
            if trait != "Hooks":
                part_methods.append(f"hook:{name}")
                if doc:
                    part_docs.append({"hook": f"hook:{name}", "doc": " ".join(doc)})
            doc = []
        if trait != "Hooks" and trait not in {p["trait"] for p in parts}:
            parts.append({
                "id": f"part:{trait}", "k": "part", "trait": trait,
                "methods": sorted(set(part_methods)), "method_docs": part_docs,
                "attr": "#[mod_api::sunrise_part]",
                "register": REGISTRAR.get(trait, "ver Registrar"),
                "doc": "Part gerada; os metodos sao hooks deste escopo.",
            })
    return methods, parts


def parse_host_traits() -> list[dict]:
    path = generated_file("sunrise-mod-vocab-*/out/mod_api_generated_host.rs")
    traits = []
    if not path:
        return traits
    text = path.read_text(errors="replace")
    for tm in re.finditer(r"pub trait (Host|ServerHost|ClientHost)\b([^{]*)\{", text):
        name, sup = tm.group(1), tm.group(2)
        areas = sorted(set(re.findall(r"::(?:host::)?\w+::(\w+)", sup)))
        traits.append({
            "id": f"host_trait:{name}", "k": "host_trait", "trait": name,
            "areas": [a for a in areas if a != name],
            "doc": {"Host": "servicos comuns aos dois lados",
                    "ServerHost": "host dos hooks de servidor; inclui Host + todas as areas *ServerHost",
                    "ClientHost": "host dos hooks de cliente; inclui Host + areas *ClientHost"}.get(name, ""),
        })
    # LevelHost: trait unico com metodos proprios (world/types.rs)
    traits.append({"id": "host_trait:LevelHost", "k": "host_trait", "trait": "LevelHost",
                   "areas": [], "doc": "host de leitura/escrita de nivel; muitos hooks recebem &dyn LevelHost ou &mut dyn LevelHost"})
    return traits


def parse_root_aliases() -> list[dict]:
    path = generated_file("sunrise-mod-vocab-*/out/mod_api_exports_root.rs")
    if not path:
        return []
    aliases = {}
    for line in path.read_text(errors="replace").splitlines():
        if "pub use" not in line:
            continue
        m = re.search(r"pub use (.+?);\s*$", line)
        if not m:
            continue
        body = m.group(1).strip()
        names: list[str] = []
        brace = re.search(r"\{([^}]*)\}", body)
        if brace:
            names = [n.strip() for n in brace.group(1).split(",") if n.strip()]
            source = body[:brace.start()].strip().rstrip(":").strip()
        else:
            names = [body.split("::")[-1].strip()]
            source = " :: ".join(part.strip() for part in body.split("::")[:-1])
        for n in names:
            if not re.match(r"^[A-Za-z_][A-Za-z0-9_]*$", n):
                continue
            if n in aliases:
                continue
            aliases[n] = {
                "id": f"type:mod_api::{n}", "k": "sym", "kind": "re_export",
                "path": f"mod_api::{n}", "sig": f"pub use {source} :: {n};",
                "of": "mod_api",
            }
    return list(aliases.values())


REGISTRAR = {
    "BlockPart": "Registrar::block_part(key, part)",
    "ItemPart": "Registrar::item_part(key, part)",
    "BlockEntityPart": "Registrar::block_entity_part(key, part)",
    "EntityPart": "Registrar::entity_part(key, part)",
    "MenuPart": "Registrar::menu_part(key, part)",
    "FluidPart": "Registrar::fluid_part(key, part)",
}


# --------------------------------------------------------------- dump rustdoc

KIND_PREFIX = {
    "struct": "type", "enum": "type", "type_alias": "type", "trait": "trait",
    "function": "fn", "variant": "variant", "constant": "const",
    "assoc_const": "const", "struct_field": "field", "module": "module",
}


def parse_dump() -> list[dict]:
    if not DUMP.exists():
        return []
    data = json.loads(DUMP.read_text())
    out = []
    for sym in data.get("symbols", []):
        kind = sym.get("kind")
        prefix = KIND_PREFIX.get(kind)
        if not prefix:
            continue
        path = sym.get("path") or ""
        if not path:
            continue
        sig = re.sub(r"\s+", " ", sym.get("signature") or "").strip()
        rec = {"id": f"{prefix}:{path}", "k": "sym", "kind": kind,
               "path": path, "sig": sig}
        out.append(rec)
    return out


def rewrite_namespace(records: list[dict]) -> list[dict]:
    """mods escrevem `mod_api::X`; o dump usa o crate real `mod_vocab::X`."""
    for rec in records:
        if rec.get("k") == "sym":
            rec["path"] = rec["path"].replace("mod_vocab::", "mod_api::")
            rec["id"] = rec["id"].split(":", 1)[0] + ":" + rec["path"]
            if rec.get("sig"):
                rec["sig"] = rec["sig"].replace("mod_vocab ::", "mod_api ::").replace("mod_vocab::", "mod_api::")
    return records


# ------------------------------------------------------------------ curadoria

README = {
    "id": "readme", "k": "readme",
    "protocol": [
        "1. Leia `meta` e os registros `ix:*` (~250 KB).",
        "2. Escolha uma `recipe` para a tarefa.",
        "3. `grep '^hook:<nome>'` (ou `sunrise-map show <id>`) para o detalhe exato.",
        "4. Escreva codigo SOMENTE com ids presentes neste arquivo.",
        "5. Valide com `cargo sunrise-mod check` ou o builder offline.",
        "6. Faltou um simbolo? PARE: ele nao existe nesta build. Nao invente.",
    ],
    "ids": {
        "hook": "hook:<nome>  — momento do jogo implementavel em Hooks",
        "event": "event:<Tipo> — campos que o hook recebe (mut = pode alterar)",
        "type": "type:<caminho> — struct/enum/alias publico",
        "fn": "fn:<caminho> — funcao publica",
        "trait": "trait:<caminho> — trait publica",
        "host": "host:<TraitArea>.<metodo> — metodo de area (o campo public diz em qual host ele aparece)",
        "host_trait": "host_trait:<Host|ServerHost|ClientHost|LevelHost> — host publico e suas areas",
        "part": "part:<Trait> — comportamento preso a um tipo registrado",
        "manifest": "manifest:<campo> — campo do sunrise-mod.toml",
        "package": "package:<regra> — regra do zip .smod",
        "recipe": "recipe:<tarefa> — passos para uma tarefa comum",
        "pitfall": "pitfall:<nome> — erro real, causa e correcao",
        "example": "example:<nome> — codigo que compila no CI",
    },
}

MANIFEST = [
    ("id", "string", True, "identidade do mod e namespace; [a-z0-9_]{1,64}"),
    ("name", "string", True, "nome exibido"),
    ("version", "semver", True, "MAJOR.MINOR.PATCH; define a identidade do pacote"),
    ("native.sunrise", "build pin", True, "8eb271b3...; build diferente = .so recusado"),
    ("dependencies", "tabela", False, "outros mods exigidos, com versao"),
    ("runtime", "tabela", False, "arquivos runtime/ que o codigo abre ao lado de si"),
    ("icon", "arquivo", False, "icon.png opcional"),
]

PACKAGE_RULES = [
    ("layout", "sunrise-mod.toml na raiz; assets/<id>/, data/<id>/, runtime/, Cargo.toml, src/lib.rs"),
    ("paths", "relativos, '/', sem '..', sem fim '.' ou espaco, sem ':' ou '\\'"),
    ("files", "somente arquivos regulares; symlink/device/executavel recusado"),
    ("executaveis", "recusado por extensao, bit de execucao e cabecalho (ELF, MZ, #!, wasm, ar)"),
    ("duplicatas", "cada caminho aparece uma vez; nomes que diferem so por caixa recusados"),
    ("fonte", "o .smod carrega o codigo-fonte, nao o .so; o jogo compila contra a build pinada"),
    ("build", "cargo sunrise-mod build gera target/sunrise-mod/<id>.smod"),
]

RECIPES = [
    {
        "id": "recipe:first-native-mod", "k": "recipe",
        "task": "criar um mod nativo que reage a um momento do jogo",
        "needs": ["manifest:id", "manifest:native.sunrise", "hook:player_logged_in",
                  "event:PlayerLoggedInEvent", "type:mod_api::Text", "example:greeter"],
        "steps": [
            "crie sunrise-mod.toml com id, name, version e [native] sunrise = pin",
            "Cargo.toml: sunrise-mod-api = { path = \".sunrise/sdk/api/crates/sunrise-mod-api\" }",
            "impl Hooks com #[mod_api::sunrise_mod] e so os metodos desejados",
            "cargo sunrise-mod check; depois build",
        ],
        "skeleton": "example:greeter",
    },
    {
        "id": "recipe:react-to-hook", "k": "recipe",
        "task": "reagir a um hook existente",
        "needs": ["hook:player_logged_in", "event:PlayerLoggedInEvent", "host:PlayersHost.player"],
        "steps": [
            "ache o hook com grep '^hook:' (side diz onde roda)",
            "leia o event: so campos com mut=true podem ser alterados",
            "implemente o metodo com a assinatura exata do registro",
            "se contract=cancel, devolva Flow::Cancel para vetar",
        ],
        "skeleton": "example:greeter",
    },
    {
        "id": "recipe:block-with-behavior", "k": "recipe",
        "task": "dar comportamento a um bloco (inclusive vanilla)",
        "needs": ["part:BlockPart", "hook:has_analog_output",
                  "hook:analog_output", "manifest:id"],
        "steps": [
            "declarar o bloco em data/<id>/sunrise/block/<nome>.json (se for seu)",
            "struct + #[mod_api::sunrise_part] impl BlockPart",
            "em Hooks::register: r.block_part(r.block_key(\"ns:nome\"), Part)",
        ],
        "skeleton": "example:block-part-gauge",
    },
    {
        "id": "recipe:item-part", "k": "recipe",
        "task": "dar comportamento a um item",
        "needs": ["part:ItemPart", "manifest:id"],
        "steps": ["struct + #[sunrise_part] impl ItemPart",
                  "Hooks::register: r.item_part(r.item_key(\"ns:nome\"), Part)"],
        "skeleton": None,
    },
    {
        "id": "recipe:attachment", "k": "recipe",
        "task": "guardar dados proprios num jogador/entidade/chunk",
        "needs": ["type:mod_api::AttachmentDescriptor", "type:mod_api::AttachmentKey"],
        "steps": ["declare um AttachmentDescriptor com codec",
                  "leia/escreva pela chave no host ou no handle",
                  "o codec decide como salva e como sincroniza"],
        "skeleton": None,
    },
    {
        "id": "recipe:network-payload", "k": "recipe",
        "task": "mandar dados entre cliente e servidor",
        "needs": ["trait:mod_api::wire::Wire", "recipe:first-native-mod"],
        "steps": ["defina um struct seu e derive mod_api::Wire",
                  "registre o payload e envie pelo host do lado correto",
                  "nao envie valores locais de render/input: copie os campos"],
        "skeleton": None,
    },
    {
        "id": "recipe:client-screen", "k": "recipe",
        "task": "desenhar HUD/tela no cliente",
        "needs": ["host_trait:ClientHost", "hook:camera_position"],
        "steps": ["use somente hooks/host de side=client",
                  "para HUD procure os hooks de draw/gui no ix:hooks",
                  "nao existe modulo client::widgets nesta build"],
        "skeleton": None,
    },
    {
        "id": "recipe:content-block", "k": "recipe",
        "task": "adicionar um bloco so com conteudo (sem Rust)",
        "needs": ["manifest:id", "package:layout"],
        "steps": ["data/<id>/sunrise/block/<nome>.json partindo de um bloco vanilla",
                  "assets/<id>/... para modelo/textura/nome",
                  "sem Cargo.toml: nada compila"],
        "skeleton": None,
    },
]

PITFALLS = [
    ("invented-event-name", "unresolved import `mod_api::CameraPoseEvent`",
     "nome inventado; a API tem CameraPositionEvent",
     "use hook:camera_position e event:CameraPositionEvent",
     ["third_person_camera", "spatial_gui"]),
    ("invented-command-hook", "unresolved import `mod_api::RunModCommandEvent` / method `run_mod_command`",
     "hook de comando com nome inventado",
     "procure no ix:hooks por 'command' e use o hook real",
     ["minecolonies", "jei_hzn"]),
    ("invented-gui-event", "unresolved import `mod_api::GuiRenderPostEvent`",
     "evento de GUI inexistente",
     "use os hooks de draw/HUD listados no ix:hooks",
     ["carryon", "effortless"]),
    ("widgets-module", "unresolved import `mod_api::client::widgets::Outcome`",
     "nao existe modulo de widgets nesta build",
     "use os tipos de screen/HUD reais; veja recipe:client-screen",
     ["navis_camera", "blazematica", "carryon"]),
    ("pathbuf-not-in-api", "cannot find `PathBuf` in `mod_api`",
     "PathBuf e de std, nao da API",
     "use std::path::PathBuf",
     ["jei_hzn", "blazematica"]),
    ("duplicate-import", "the name `PathBuf` is defined multiple times",
     "import duplicado",
     "remova um dos imports",
     ["blazematica"]),
    ("wrong-side", "method exists on ServerHost but not ClientHost",
     "chamada no lado errado; o host e tipado por lado",
     "cheque side no registro do hook",
     []),
    ("non-exhaustive", "cannot construct `XEvent` / missing fields",
     "eventos sao #[non_exhaustive]: nao construa, so leia/edite campos",
     "use .. ao desestruturar e nunca construa o evento",
     []),
    ("trait-signature", "method `render` has an incompatible type for trait",
     "assinatura nao bate com a trait real",
     "copie a assinatura exata do registro hook/part",
     ["jade"]),
    ("deadlock-reentrant", "travamento ao chamar o host dentro de um callback",
     "lock mantido durante chamada ao host",
     "solte os locks antes de chamar o host",
     []),
]

EXAMPLES = [
    {
        "id": "example:greeter", "k": "example", "title": "saudar ao entrar",
        "compiles": True,
        "uses": ["hook:player_logged_in", "event:PlayerLoggedInEvent", "type:mod_api::Text"],
        "code": (
            "use mod_api::{Hooks, PlayerLoggedInEvent, ServerHost, Text};\n\n"
            "#[derive(Default)]\nstruct Mod;\n\n"
            "#[mod_api::sunrise_mod]\n"
            "impl Hooks for Mod {\n"
            "    fn player_logged_in(&self, host: &mut dyn ServerHost, event: &mut PlayerLoggedInEvent<'_>) {\n"
            "        if let Some(player) = host.player(event.player) {\n"
            "            let _ = player.tell(host, Text::literal(\"bem-vindo!\"));\n"
            "        }\n"
            "    }\n"
            "}\n"
        ),
    },
    {
        "id": "example:block-part-gauge", "k": "example", "title": "comparador 15 no stone",
        "compiles": True,
        "uses": ["part:BlockPart", "hook:has_analog_output",
                 "hook:analog_output", "host_trait:LevelHost"],
        "code": (
            "use mod_api::{AnalogOutputEvent, BlockPart, HasAnalogOutputEvent, Hooks,\n"
            "              LevelHost, LevelRandomHost, Registrar, RegistrationContext};\n\n"
            "#[derive(Default)]\nstruct Mod;\nstruct Gauge;\n\n"
            "#[mod_api::sunrise_part]\n"
            "impl BlockPart for Gauge {\n"
            "    fn has_analog_output(&self, _: &dyn LevelHost, event: &mut HasAnalogOutputEvent) {\n"
            "        event.output = true;\n"
            "    }\n"
            "    fn analog_output(&self, _: &mut dyn LevelRandomHost, event: &mut AnalogOutputEvent) {\n"
            "        event.output = 15;\n"
            "    }\n"
            "}\n\n"
            "#[mod_api::sunrise_mod]\n"
            "impl Hooks for Mod {\n"
            "    fn register(&self, r: &mut dyn Registrar, _: &RegistrationContext) {\n"
            "        let stone = r.block_key(\"minecraft:stone\");\n"
            "        r.block_part(stone, Gauge);\n"
            "    }\n"
            "}\n"
        ),
    },
    {
        "id": "example:camera-position-clamp", "k": "example", "title": "limitar a camera no eixo Y",
        "compiles": True,
        "uses": ["hook:camera_position", "event:CameraPositionEvent"],
        "code": (
            "use mod_api::{CameraPositionEvent, ClientHost, Hooks};\n\n"
            "#[derive(Default)]\nstruct Mod;\n\n"
            "#[mod_api::sunrise_mod]\n"
            "impl Hooks for Mod {\n"
            "    fn camera_position(&self, _host: &dyn ClientHost, event: &mut CameraPositionEvent<'_>) {\n"
            "        let _ = event.partial;\n"
            "        let _ = event.position.set([None, Some(100.0), None]);\n"
            "    }\n"
            "}\n"
        ),
    },
]


# ---------------------------------------------------------------------- saida

def build_records() -> tuple[list[dict], dict]:
    hooks = parse_hooks()
    hook_names = {h["name"] for h in hooks}
    events = parse_events()
    hosts = parse_hosts()
    for host in hosts:
        trait = host["trait"]
        if trait.endswith("ServerHost"):
            host["public"] = "ServerHost"
        elif trait.endswith("ClientHost"):
            host["public"] = "ClientHost"
        else:
            host["public"] = "Host"
    host_traits = parse_host_traits()
    generated, parts = parse_generated_traits(hook_names)
    aliases = parse_root_aliases()
    syms = rewrite_namespace(parse_dump())

    # liga cada hook ao seu evento e a assinatura real do trait gerado
    for hook in hooks:
        candidate = pascal(hook["name"]) + "Event"
        if candidate in events:
            hook["event"] = f"event:{candidate}"
        real = generated.get(hook["name"])
        if real:
            hook["decl_sig"] = hook.get("sig")
            hook["sig"] = real["sig"]
            hook["owner_trait"] = real["owner_trait"]
            if real["host_arg"]:
                hook["host_arg"] = real["host_arg"]

    records: list[dict] = [README]
    for name, value, required, doc in MANIFEST:
        records.append({"id": f"manifest:{name}", "k": "manifest", "field": name,
                        "type": value, "required": required, "doc": doc})
    for rule, text in PACKAGE_RULES:
        records.append({"id": f"package:{rule}", "k": "package", "rule": rule, "doc": text})
    records.extend(RECIPES)
    for name, symptom, cause, fix, seen in PITFALLS:
        records.append({"id": f"pitfall:{name}", "k": "pitfall", "symptom": symptom,
                        "cause": cause, "fix": fix, "seen_in": seen})
    records.extend(EXAMPLES)
    records.extend(hooks)
    records.extend(events.values())
    records.extend(hosts)
    records.extend(host_traits)
    records.extend(parts)
    records.extend(syms)
    records.extend(aliases)

    # indices compactos
    index = [
        {"id": "ix:hooks", "k": "ix", "what": "hooks",
         "items": [[h["name"], h.get("side"), h.get("contract"), h.get("doc", "")[:110]]
                   for h in sorted(hooks, key=lambda x: x["name"])]},
        {"id": "ix:events", "k": "ix", "what": "events",
         "items": sorted(events)},
        {"id": "ix:parts", "k": "ix", "what": "parts",
         "items": [[p["trait"], p["register"]] for p in parts]},
        {"id": "ix:hosts", "k": "ix", "what": "hosts",
         "items": sorted({(h["trait"], h["public"]) for h in hosts})},
        {"id": "ix:host_traits", "k": "ix", "what": "host_traits",
         "items": [[t["trait"], t["areas"]] for t in host_traits]},
        {"id": "ix:recipes", "k": "ix", "what": "recipes",
         "items": [[r["id"], r["task"]] for r in RECIPES]},
        {"id": "ix:pitfalls", "k": "ix", "what": "pitfalls",
         "items": [[f"pitfall:{p[0]}", p[1]] for p in PITFALLS]},
    ]
    counts = {
        "hook": len(hooks), "event": len(events), "host": len(hosts),
        "host_trait": len(host_traits), "part": len(parts),
        "sym": len(syms), "alias": len(aliases),
        "recipe": len(RECIPES), "pitfall": len(PITFALLS),
        "example": len(EXAMPLES),
        "manifest": len(MANIFEST), "package": len(PACKAGE_RULES),
    }
    return records, {"counts": counts, "index": index}


def emit(records: list[dict], extra: dict) -> None:
    body = [json.dumps(r, ensure_ascii=False, separators=(",", ":")) for r in records]
    digest = hashlib.sha256("\n".join(body).encode()).hexdigest()
    meta = {
        "id": "meta", "k": "meta", "format": "sunrise-mod-mappings",
        "format_version": FORMAT_VERSION, "sunrise": PIN, "rustc": RUSTC,
        "counts": extra["counts"], "sha256": digest,
        "generator": "gen-mappings.py 2.0.0",
        "note": "vocabulario fechado: id ausente = simbolo inexistente nesta build",
        "order": "meta, readme, ix:*, curadoria, detalhe (id)",
    }
    lines = [json.dumps(meta, ensure_ascii=False, separators=(",", ":"))]
    for rec in extra["index"]:
        lines.append(json.dumps(rec, ensure_ascii=False, separators=(",", ":")))
    lines.extend(body)
    OUT.write_text("\n".join(lines) + "\n")
    print(f"OK {OUT} ({OUT.stat().st_size/1e6:.2f} MB, {len(lines)} registros)")


def check() -> int:
    if not OUT.exists():
        print(f"faltando {OUT}", file=sys.stderr)
        return 1
    ids, counts = set(), {}
    bad = []
    for number, line in enumerate(OUT.read_text().splitlines(), 1):
        try:
            rec = json.loads(line)
        except json.JSONDecodeError as exc:
            bad.append((number, str(exc)))
            continue
        if "id" not in rec:
            bad.append((number, "sem id"))
            continue
        ids.add(rec["id"])
        counts[rec["k"]] = counts.get(rec["k"], 0) + 1
    refs = []
    for line in OUT.read_text().splitlines():
        rec = json.loads(line)
        for key in ("needs", "uses"):
            refs.extend(rec.get(key) or [])
        if rec.get("skeleton"):
            refs.append(rec["skeleton"])
        if rec.get("event"):
            refs.append(rec["event"])
    missing = sorted({r for r in refs if r not in ids})
    print("registros por tipo:", json.dumps(counts, sort_keys=True))
    print("ids:", len(ids), "| refs quebradas:", len(missing))
    for m in missing:
        print("  FALTA", m)
    for number, why in bad[:10]:
        print("  LINHA RUIM", number, why)
    return 0 if not missing and not bad else 1


if __name__ == "__main__":
    if "--check" in sys.argv:
        sys.exit(check())
    records, extra = build_records()
    emit(records, extra)
    sys.exit(check())
