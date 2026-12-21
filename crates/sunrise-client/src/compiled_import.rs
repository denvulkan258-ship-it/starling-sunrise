//! Starling: mods compiled outside the game. `<game folder>/compiled-mods/` holds `native-mods.json`,
//! the `.so` files it lists and `sunrise-native-mods/<id>/`. At each start they are laid over the
//! private `native-libs`, one per mod id. The player's folder is only read.
use std::collections::{BTreeMap, BTreeSet};
use std::path::{Component, Path};
use std::{fs, io};

use serde_json::{Value, json};
use sha2::{Digest, Sha256};

pub const FOLDER: &str = "compiled-mods";
const RECORD: &str = "native-mods.json";
const PACKAGES: &str = "sunrise-native-mods";
/// The Rust the game is built with: the loader refuses every library if one differs.
const RUSTC: &str = "1.99.1";

fn plain(name: &str) -> bool {
    let mut parts = Path::new(name).components();
    matches!((parts.next(), parts.next()), (Some(Component::Normal(_)), None))
}

fn rows(folder: &Path) -> Result<Vec<Value>, String> {
    let text = match fs::read_to_string(folder.join(RECORD)) {
        Ok(text) => text,
        Err(e) if e.kind() == io::ErrorKind::NotFound => return Ok(Vec::new()),
        Err(e) => return Err(format!("{RECORD}: {e}")),
    };
    let record: Value = serde_json::from_str(&text).map_err(|e| format!("{RECORD}: {e}"))?;
    record["libraries"]
        .as_array()
        .cloned()
        .ok_or_else(|| format!("{RECORD}: no libraries"))
}

/// The row's mod id and version, when its library in `folder` is whole and made for `build`.
fn check(folder: &Path, row: &Value, build: &str) -> Result<(String, String), String> {
    let text = |key: &str| row[key].as_str().unwrap_or_default();
    let (id, file, sha) = (text("mod"), text("file"), text("sha256"));
    if !plain(id) || !plain(file) {
        return Err(format!("{id}: bad mod or file name"));
    }
    let identity: Vec<&str> = text("identity").split(' ').collect();
    if identity.len() < 4 || identity[0] != build || identity[1] != id || identity[3] != RUSTC {
        return Err(format!("{id}: not made for build {build} with Rust {RUSTC}"));
    }
    let bytes = fs::read(folder.join(file)).map_err(|e| format!("{id}: {file}: {e}"))?;
    let found: String = Sha256::digest(&bytes).iter().map(|b| format!("{b:02x}")).collect();
    if !found.eq_ignore_ascii_case(sha) {
        return Err(format!("{id}: {file} does not match its sha256"));
    }
    if !folder.join(PACKAGES).join(id).is_dir() {
        return Err(format!("{id}: {PACKAGES}/{id} is missing"));
    }
    Ok((id.to_owned(), identity[2].to_owned()))
}

/// Copies folders and regular files; links are left out.
fn copy_tree(from: &Path, to: &Path) -> io::Result<()> {
    let kind = fs::symlink_metadata(from)?.file_type();
    if kind.is_dir() {
        fs::create_dir_all(to)?;
        for entry in fs::read_dir(from)? {
            let entry = entry?;
            copy_tree(&entry.path(), &to.join(entry.file_name()))?;
        }
    } else if kind.is_file() {
        fs::copy(from, to)?;
    }
    Ok(())
}

/// Lays `shared`'s libraries over `private/native-libs`, whole or not at all. Mods in `off` are
/// left out. Returns what was refused, one line each.
pub fn import(
    shared: &Path,
    private: &Path,
    build: &str,
    off: &BTreeSet<String>,
) -> Result<Vec<String>, String> {
    let _ = fs::create_dir_all(shared);
    let libs = private.join("native-libs");
    let mut refused = Vec::new();
    let mut chosen = BTreeMap::new();
    for row in rows(shared)? {
        if off.contains(row["mod"].as_str().unwrap_or_default()) {
            continue;
        }
        match check(shared, &row, build) {
            Ok((id, version)) => {
                chosen.insert(id, (row, version, shared));
            }
            Err(why) => refused.push(why),
        }
    }
    if chosen.is_empty() {
        return Ok(refused);
    }
    // The libraries already there (compiled in the game) stay, unless the player's replaces them.
    for row in rows(&libs).unwrap_or_default() {
        let id = row["mod"].as_str().unwrap_or_default();
        if !chosen.contains_key(id) && !off.contains(id) {
            if let Ok((id, version)) = check(&libs, &row, build) {
                chosen.insert(id, (row, version, libs.as_path()));
            }
        }
    }
    let next = private.join("native-libs.next");
    let _ = fs::remove_dir_all(&next);
    let io = |e: io::Error| format!("{}: {e}", next.display());
    fs::create_dir_all(next.join(PACKAGES)).map_err(io)?;
    let (mut libraries, mut mods) = (Vec::new(), Vec::new());
    for (id, (row, version, from)) in &chosen {
        let file = row["file"].as_str().unwrap_or_default();
        fs::copy(from.join(file), next.join(file)).map_err(io)?;
        copy_tree(&from.join(PACKAGES).join(id), &next.join(PACKAGES).join(id)).map_err(io)?;
        libraries.push(row.clone());
        mods.push(json!({"id": id, "version": version}));
    }
    fs::write(next.join(RECORD), json!({"libraries": libraries}).to_string()).map_err(io)?;
    fs::write(next.join("build.json"), json!({"mods": mods, "build": build}).to_string())
        .map_err(io)?;
    let _ = fs::remove_dir_all(&libs);
    fs::rename(&next, &libs).map_err(io)?;
    Ok(refused)
}

#[cfg(test)]
mod tests {
    use super::*;

    fn put(dir: &Path, id: &str, bytes: &str, rustc: &str) -> Value {
        fs::create_dir_all(dir.join(PACKAGES).join(id)).unwrap();
        fs::write(dir.join(PACKAGES).join(id).join("sunrise-mod.toml"), id).unwrap();
        fs::write(dir.join(format!("lib{id}.so")), bytes).unwrap();
        let sha: String = Sha256::digest(bytes).iter().map(|b| format!("{b:02x}")).collect();
        json!({"mod": id, "file": format!("lib{id}.so"), "sha256": sha,
               "identity": format!("B {id} 1.0.0 {rustc} src none unwind")})
    }

    fn record(dir: &Path, rows: Vec<Value>) {
        fs::write(dir.join(RECORD), json!({"libraries": rows}).to_string()).unwrap();
    }

    #[test]
    fn imports_merges_updates_and_refuses_one_by_one() {
        let root = std::env::temp_dir().join(format!("compiled-{}", std::process::id()));
        let _ = fs::remove_dir_all(&root);
        let (shared, private) = (root.join("shared"), root.join("private"));
        let libs = private.join("native-libs");
        fs::create_dir_all(&shared).unwrap();
        fs::create_dir_all(&libs).unwrap();
        let inside = put(&libs, "inapp", "x", RUSTC);
        record(&libs, vec![inside]);
        let good = put(&shared, "good", "one", RUSTC);
        let old = put(&shared, "old", "y", "1.96.0");
        record(&shared, vec![good, old.clone()]);
        let off = BTreeSet::new();
        assert_eq!(import(&shared, &private, "B", &off).unwrap().len(), 1);
        assert_eq!(rows(&libs).unwrap().len(), 2);
        let newer = put(&shared, "good", "two", RUSTC);
        record(&shared, vec![newer, old]);
        import(&shared, &private, "B", &off).unwrap();
        import(&shared, &private, "B", &off).unwrap();
        assert_eq!(rows(&libs).unwrap().len(), 2);
        assert_eq!(fs::read_to_string(libs.join("libgood.so")).unwrap(), "two");
        assert!(shared.join("libgood.so").is_file());
        fs::remove_dir_all(&root).unwrap();
    }
}
