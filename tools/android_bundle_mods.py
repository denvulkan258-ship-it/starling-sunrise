#!/usr/bin/env python3
"""Link mods into libsunrise_android.so as built-ins (one library, nothing loaded at run time).

    python3 tools/android_bundle_mods.py freecam chisel    # only these
    python3 tools/android_bundle_mods.py                   # every eligible mod

Rewrites this checkout: run it on a CI runner, never on a tree you edit. Do not run
`android_native_sdk.py prepare` with it, and do not set -C prefer-dynamic.
"""
import re
import shutil
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT / "tools"))
import android_native_sdk as sdk  # noqa: E402

SOURCE = ROOT / "sunrise-native-mods"
DEST = "native-mods-build"


def insert_after(path: Path, marker: str, text: str) -> None:
    content = path.read_text(encoding="utf-8")
    if content.count(marker) != 1:
        sys.exit(f"{path}: expected exactly one {marker!r}")
    path.write_text(content.replace(marker, marker + text), encoding="utf-8")


def builtin_manifest(text: str) -> str:
    """A built-in declares builtin = true and has no [native] table."""
    keep, skipping = [], False
    for line in text.splitlines():
        if line.startswith("["):
            skipping = line.strip() == "[native]"
        if not skipping and not re.match(r"(builtin|default_enabled)\s*=", line):
            keep.append(line)
    return "builtin = true\ndefault_enabled = true\n" + "\n".join(keep) + "\n"


def main(wanted: list[str]) -> None:
    mods = []
    for folder in sorted(SOURCE.iterdir()):
        manifest = folder / "sunrise-mod.toml"
        if not manifest.is_file() or (wanted and folder.name not in wanted):
            continue
        if re.search(r"^\[+native\.", manifest.read_text(encoding="utf-8"), re.M):
            print(f"skipped (needs [native.*] patches): {folder.name}")
            continue
        mods.append(folder)
    missing = set(wanted) - {m.name for m in mods}
    if missing:
        sys.exit(f"not found or not eligible: {', '.join(sorted(missing))}")
    if not mods:
        sys.exit("no mods to bundle")

    dependencies, entries, names = "", "", []
    for folder in mods:
        work = ROOT / DEST / folder.name
        shutil.copytree(folder, work, ignore=shutil.ignore_patterns("target", ".sunrise"))
        data = sdk.tomllib.loads((work / "sunrise-mod.toml").read_text(encoding="utf-8"))
        cargo = sdk.tomllib.loads((work / "Cargo.toml").read_text(encoding="utf-8"))
        mod_id = data["id"]
        sdk.own_crates(work, cargo)
        (work / "Cargo.toml").write_text(
            sdk.package_manifest(mod_id, data["version"], cargo, work, "rlib"), encoding="utf-8")
        manifest = work / "sunrise-mod.toml"
        manifest.write_text(builtin_manifest(manifest.read_text(encoding="utf-8")), encoding="utf-8")
        hooks = sdk.hooks_path(work / "src").replace("crate", mod_id, 1)
        dependencies += f'{mod_id} = {{ package = "smod-{mod_id}", path = "../../{DEST}/{folder.name}" }}\n'
        entries += (
            "    sunrise_mod_host::BuiltInMod {\n"
            f'        manifest_toml: include_str!("../../../{DEST}/{folder.name}/sunrise-mod.toml"),\n'
            f"        hooks: {hooks},\n"
            "    },\n")
        names.append(f"../../{DEST}/{folder.name}")

    insert_after(ROOT / "Cargo.toml", "members = [\n", f'    "{DEST}/*",\n')
    insert_after(ROOT / "crates/sunrise-android/Cargo.toml",
                 "[target.'cfg(target_os = \"android\")'.dependencies]\n", dependencies)
    insert_after(ROOT / "crates/sunrise-client/src/android_lib.rs",
                 "const BUILTINS: &[sunrise_mod_host::BuiltInMod] = &[\n", entries)

    # build.rs embeds each built-in's manifest, assets and data in the library.
    build = ROOT / "crates/sunrise-android/build.rs"
    text = build.read_text(encoding="utf-8")
    found = re.search(r"const BUILTINS: \[&str; (\d+)\] = \[", text)
    if not found:
        sys.exit("build.rs: BUILTINS list not found")
    extra = "".join(f'"{name}", ' for name in names)
    header = f"const BUILTINS: [&str; {int(found[1]) + len(names)}] = [{extra}"
    build.write_text(text[:found.start()] + header + text[found.end():], encoding="utf-8")
    print(f"bundled {len(mods)} mods: {', '.join(m.name for m in mods)}")


if __name__ == "__main__":
    main(sys.argv[1:])
