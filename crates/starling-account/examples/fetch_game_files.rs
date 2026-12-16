use starling_account::files::{Pins, Sources, Wanted, download};
use std::path::PathBuf;

fn main() {
    let out = std::env::args()
        .nth(1)
        .map(PathBuf::from)
        .unwrap_or_else(|| PathBuf::from("game-files"));
    std::fs::create_dir_all(&out).expect("create output dir");
    let pins = Pins::starling();
    let wanted = Wanted {
        server: true,
        libraries: true,
        assets: true,
    };
    let installed = download(
        &Sources::live(),
        &pins,
        &out,
        wanted,
        &|p| {
            if p.files % 100 == 0 || p.files == p.files_total {
                eprintln!(
                    "Downloading: {}/{} files ({} / {} MB)",
                    p.files,
                    p.files_total,
                    p.downloaded_bytes / 1_000_000,
                    p.bytes_total / 1_000_000
                );
            }
        },
        &|| false,
    )
    .expect("download game files");
    let done = serde_json::json!({
        "version": pins.version,
        "client": installed.client_jar,
        "server": installed.server_jar,
    });
    std::fs::write(out.join("starling-files.json"), done.to_string())
        .expect("write starling-files.json");
    eprintln!("Done! Saved to {}", out.display());
}
