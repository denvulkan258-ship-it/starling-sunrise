fn main() {
    // ------------------------------------------------------------------------
    // 1. Compila classes Java para target/classes (se necessario)
    // ------------------------------------------------------------------------
    let manifest_dir = std::env::var("CARGO_MANIFEST_DIR").unwrap();
    let java_dir = std::path::Path::new(&manifest_dir).join("src/java");
    let out_dir = std::path::Path::new(&manifest_dir).join("target/classes");

    if out_dir.exists() {
        println!("[BUILD] Classes Java ja compiladas em target/classes/");
    } else if java_dir.exists() {
        println!("[BUILD] Compilando classes Java...");
        std::fs::create_dir_all(&out_dir).unwrap();
        let java_files: Vec<_> = walkdir_recursive(&java_dir)
            .into_iter()
            .filter(|e| e.extension().map_or(false, |ext| ext == "java"))
            .collect();
        if java_files.is_empty() {
            panic!("Nenhum arquivo .java encontrado em {:?}", java_dir);
        }
        println!("[BUILD] Encontrados {} arquivos .java", java_files.len());
        let status = std::process::Command::new("javac")
            .args(java_files.iter().map(|p| p.to_str().unwrap()))
            .arg("-d")
            .arg(&out_dir)
            .status()
            .expect("falha ao executar javac");
        if !status.success() {
            panic!("javac falhou");
        }
        println!("[BUILD] {} classe(s) Java compilada(s)", java_files.len());
    }
    println!("cargo:rerun-if-changed=src/java/");

    // ------------------------------------------------------------------------
    // 2. Linka a biblioteca nativa libjvm.so (necessaria para JNI_CreateJavaVM)
    // ------------------------------------------------------------------------
    link_libjvm();
}

/// Busca recursiva de arquivos em um diretorio.
fn walkdir_recursive(dir: &std::path::Path) -> Vec<std::path::PathBuf> {
    let mut result = Vec::new();
    if let Ok(entries) = std::fs::read_dir(dir) {
        for entry in entries.filter_map(|e| e.ok()) {
            let path = entry.path();
            if path.is_dir() {
                result.extend(walkdir_recursive(&path));
            } else {
                result.push(path);
            }
        }
    }
    result
}

fn link_libjvm() {
    let candidates = [
        "/usr/local/sdkman/candidates/java/25.0.5.0+2-ms/lib/server/libjvm.so",
        "/usr/local/sdkman/candidates/java/21.0.13.0+2-ms/lib/server/libjvm.so",
        "/usr/lib/jvm/default/lib/server/libjvm.so",
        "/usr/lib/jvm/java-17-openjdk/lib/server/libjvm.so",
        "/usr/lib/jvm/java-11-openjdk/lib/server/libjvm.so",
        "/usr/lib/jvm/java-21-openjdk/lib/server/libjvm.so",
        "/usr/lib/jvm/java-25-openjdk/lib/server/libjvm.so",
        "/usr/local/lib/jvm/lib/server/libjvm.so",
    ];

    let mut found = None;
    for c in &candidates {
        if std::path::Path::new(c).exists() {
            found = Some(c.to_string());
            break;
        }
    }

    if let Some(path) = found {
        println!("[BUILD] Encontrada libjvm em: {}", path);
        let lib_dir = std::path::Path::new(&path)
            .parent()
            .unwrap()
            .to_string_lossy()
            .to_string();
        println!("cargo:rustc-link-search=native={}", lib_dir);
        println!("cargo:rustc-link-lib=dylib=jvm");
    } else {
        println!("[BUILD] AVISO: libjvm.so nao encontrada nos caminhos padrao.");
        println!("cargo:rustc-link-lib=dylib=jvm");
    }
}
