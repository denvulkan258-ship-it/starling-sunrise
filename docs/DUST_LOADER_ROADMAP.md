# STAINEDUST Java Mod Loader — Objetivos, Arquitetura e Progresso

Este documento registra o estado oficial da integração do ecossistema Java (`Dustapi.jar`, `Stardustloader.jar` e `DustBrige`) ao **starling-sunrise**.

---

## 1. Objetivo

Permitir que mods Java (`.jar`) sejam carregados **em tempo de execução**, sem precisar recompilar o jogo ou reinstalar o APK a cada mod adicionado, atualizado ou removido:

```text
[ Sunrise Engine (Rust) ]
          │
          ▼  hook / tick / evento
[ dust_bridge (libdust_bridge.so) ]
          │  dlopen("libjvm.so") + JNI Invocation API
          ▼
[ OpenJDK 25 JVM (Android 30 arm64-v8a, NDK r29) ]
          │
          ▼
[ Stardustloader.jar ]
          ├── carrega Dustapi.jar (API completa)
          └── varre mods/*.jar (@DustMod / @DustHook)
```

### Relação com os 3 modelos nativos do Sunrise
- **Embutido (`builtins.rs`)**: código Rust compilado dentro do `.so` do jogo.
- **Separado (`sunrise-native-mods/`)**: `.so` carregado na inicialização. É onde o `dust_bridge` entra inicialmente para maior mobilidade.
- **Mixin (`wrench`)**: altera código Rust antes da compilação. Mixins Java (ASM/Sponge) **não** funcionam em código Rust compilado em runtime; para substituir mixins usamos os **835 hooks oficiais + `Flow::Cancel / Continue`**.
- **Mods Java (`.jar`)**: ficam **100% dinâmicos** fora do `.so` do jogo.

---

## 2. Descoberta crucial do runtime JVM

O OpenJDK 25 instalado no Termux já fornece um `libjvm.so` pronto para Android:

- **Caminho**: `/data/data/com.termux/files/usr/lib/jvm/java-25-openjdk/lib/server/libjvm.so`
- **Formato**: `ELF shared object, 64-bit LSB arm64, for Android 30, built by NDK r29 (14206865), stripped`
- **Versão Java**: `openjdk 25.0.3` (`aarch64`)

Isso permite carregar `.jar` padrão diretamente via `dlopen` + `JNI_CreateJavaVM`, sem precisar converter mods para `.dex`.

---

## 3. Cobertura offline validada (`sunrise-8ecc7b40.map.jsonl`)

No protótipo offline em `/root/dust-sim/dist/`:

| Bloco | Gerado / Total | Cobertura | Artefato |
|---|---:|---:|---|
| **Hooks** (`io.stainedust.api.hook.*`) | **835 / 835** | **100%** | `Dustapi.jar` |
| **Events** (`io.stainedust.api.event.*`) | **577 / 577** | **100%** | `Dustapi.jar` |
| **Host traits** (`io.stainedust.api.host.*`) | **4 / 4** | **100%** | `Dustapi.jar` |
| **Host functions** (`221` interfaces de área) | **1.534 / 1.534** | **100%** | `Dustapi.jar` |
| **Loader** | `StardustLoader` | Funcional | `Stardustloader.jar` |
| **Ponte JNI** | `DustBrige.so` | Funcional | `DustBrige.so` |
| **Mod de teste** | `CoordsMod` (XYZ + HP + tick) | Validado (5 ticks) | `mods/CoordsMod.jar` |

*(Nos mappings oficiais há 1 referência quebrada conhecida: `trait:mod_api::wire::Wire`.)*

---

## 4. Checklist de progresso

- [x] Toolchain local validada (`rustc 1.96.0`, `javac 25.0.3`, `jar 25.0.3`, `clang`)
- [x] `libjvm.so` Android 30 `arm64-v8a` (NDK r29) identificado
- [x] `Dustapi.jar` completo (960 KB) compilado com **zero erros** (835 hooks + 577 events + 4 `host_trait` + 1.534 métodos de host)
- [x] `Stardustloader.jar` compilado e validado offline
- [x] `DustBrige.so` + `game_sim` validados offline com `CoordsMod.jar`
- [x] Mod nativo `sunrise-native-mods/dust_bridge/` criado e enviado (`ecb75192` em `perf.new`) com `dlopen` de `libjvm.so`
- [x] Ponte JNI real em Rust puro (`src/jni.rs`, zero crates): `JNI_CreateJavaVM`, `RegisterNatives` de `io.stainedust.api.Host`, `StardustLoader.init(modsDir)` e `StardustLoader.dispatchPlayerTick(x, y, z, tick)` a cada `ServerTickEnd`, com estado real do jogador lido via `ServerHost` (`entity.position`, `LivingRef::health`, `event.context.tick`). Validado no `game_sim` offline (5 ticks com `CoordsMod.jar`).
- [x] Enfileirar mensagens do `Host.sendMessage` (JNI) e mostrá-las na barra de ação (HUD) via `client_tick_post` + `set_overlay_message` (item 2)
- [ ] Fazer o retorno `Flow::Cancel / Continue` chegar ao Rust
- [ ] Implementar callbacks nativos reais de `host` em Rust (começando por jogador, mundo/blocos, mensagens e `add_pack_finders` para mods de conteúdo)
- [x] Empacotar `libjvm.so` (via `jre25.tar.xz`), `Dustapi.jar`, `Stardustloader.jar` e `CoordsMod.jar` no APK Android (`STAINEDUST`, `arm64-v8a`)
- [ ] Testar `CoordsMod.jar` no APK real sem recompilar o jogo

---

## 5. Mapa de integração no `starling-sunrise`

- `sunrise-native-mods/dust_bridge/` — ponte nativa `libdust_bridge.so` (criada)
- `crates/sunrise-mod-host/src/builtins.rs` — ponto opcional para embutir o bridge no APK único
- `crates/sunrise-mod-host/src/native_libraries.rs` e `loading.rs` — carregamento de mods `.so` separados
- `crates/sunrise-mod-runtime/src/` — despacho real de hooks, subscribers e registros
- `crates/sunrise-android/` — empacotamento Android (`Cargo.toml` e `build.rs`)
