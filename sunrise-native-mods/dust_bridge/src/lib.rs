//! # dust_bridge — Ponte Nativa Rust ↔ JVM (STAINEDUST)
//!
//! Este mod nativo do Sunrise carrega a **JVM (`libjvm.so`) dinamicamente via `dlopen`**
//! em tempo de execução, sem precisar recompilar o jogo ou o APK quando um mod Java muda.
//!
//! ## Fluxo de inicialização
//! 1. O Sunrise carrega este mod (embutido no `.so` do jogo ou como mod separado).
//! 2. No primeiro `server_tick`, `jni::ensure_runtime()` procura `libjvm.so`:
//!    - Variável de ambiente `DUST_LIBJVM` (se definida);
//!    - Caminho padrão do OpenJDK 25 no Termux (Android 30 `arm64-v8a`, NDK r29).
//! 3. Com `JNI_CreateJavaVM`, a JVM sobe com o classpath de `DUST_CLASSPATH`
//!    (padrão: `Dustapi.jar` e `Stardustloader.jar`).
//! 4. O bridge registra os métodos nativos de `io.stainedust.api.Host`
//!    (`sendMessage`, `getPlayerX/Y/Z`, `getPlayerHealth`, `getTickCount`) e
//!    chama `StardustLoader.init(modsDir)`, que varre a pasta `dustmods/`,
//!    descobre `@DustMod` e registra `@DustHook`.
//! 5. A cada tick do servidor (`ServerTickEnd`), o bridge lê a posição e a vida
//!    do primeiro jogador real pelo `ServerHost`, atualiza o estado lido pelo
//!    Java e chama `StardustLoader.dispatchPlayerTick(x, y, z, tick)`.
//!
//! O código JNI de baixo nível (tabela de funções, callbacks, criação da JVM)
//! vive em `src/jni.rs` e não usa nenhuma crate externa.

mod jni;

use std::sync::atomic::{AtomicBool, Ordering};

use mod_api::{
    ClientHost, ClientTickPostEvent, ClientTickPreEvent, Flow, Hooks, PlayerLoggedInEvent,
    PlayerLoginEvent, ServerHost, ServerTickEvent, ServerTickPhase, Text,
};

/// Caminho padrão dos JARs de runtime (`Dustapi.jar` e `Stardustloader.jar`)
/// no ambiente de desenvolvimento (Termux). Pode ser trocado pela variável
/// de ambiente `DUST_CLASSPATH`.
const DEFAULT_CLASSPATH: &str =
    "/root/dust-sim/dist/Dustapi.jar:/root/dust-sim/dist/Stardustloader.jar";

/// Pasta padrão onde o `Stardustloader.jar` procura mods `.jar` no ambiente
/// de desenvolvimento. Pode ser trocada pela variável de ambiente `DUST_MODS_DIR`.
const DEFAULT_MODS_DIR: &str = "dustmods";

/// No APK (Android) os arquivos vêm de `SUNRISE_PRIVATE`: os JARs ficam na
/// raiz dessa pasta e os mods Java na subpasta `dustmods/`.
fn default_classpath() -> String {
    if let Some(private) = std::env::var_os("SUNRISE_PRIVATE").filter(|s| !s.is_empty()) {
        let p = std::path::Path::new(&private);
        format!(
            "{}:{}",
            p.join("Dustapi.jar").display(),
            p.join("Stardustloader.jar").display()
        )
    } else {
        DEFAULT_CLASSPATH.to_string()
    }
}

fn default_mods_dir() -> String {
    if let Some(private) = std::env::var_os("SUNRISE_PRIVATE").filter(|s| !s.is_empty()) {
        format!("{}/dustmods", private.to_string_lossy())
    } else {
        DEFAULT_MODS_DIR.to_string()
    }
}

/// Garante que o log de inicialização aparece uma única vez.
static LOGGED: AtomicBool = AtomicBool::new(false);

/// Lê o classpath da JVM (ambiente ou padrão, com fallback para `SUNRISE_PRIVATE`).
fn classpath() -> String {
    std::env::var("DUST_CLASSPATH").unwrap_or_else(|_| default_classpath())
}

/// Lê a pasta de mods Java (ambiente ou padrão, com fallback para `SUNRISE_PRIVATE`) e garante que ela existe.
fn mods_dir() -> String {
    let dir = std::env::var("DUST_MODS_DIR").unwrap_or_else(|_| default_mods_dir());
    if let Err(err) = std::fs::create_dir_all(&dir) {
        eprintln!("[DustBridge] Aviso ao criar pasta '{dir}': {err}");
    }
    dir
}

/// Inicializa a JVM uma vez (thread-safe) e informa quantos mods Java carregaram.
fn ensure_runtime() -> Result<i32, String> {
    let loaded = jni::ensure_runtime(&classpath(), &mods_dir())?;
    if !LOGGED.swap(true, Ordering::Relaxed) {
        eprintln!("[DustBridge] JVM iniciada; mods Java carregados: {loaded}");
        for m in jni::loaded_mods() {
            eprintln!("[DustBridge]   mod: {m}");
        }
    }
    Ok(loaded)
}

/// Estrutura principal do mod nativo `dust_bridge`.
#[derive(Default)]
pub struct DustBridge;

impl DustBridge {
    pub fn new() -> Self {
        Self
    }

    /// Garante que a JVM está ativa e devolve `true` se estiver pronta.
    pub fn is_jvm_ready(&self) -> bool {
        ensure_runtime().is_ok()
    }
}

#[mod_api::sunrise_mod]
impl Hooks for DustBridge {
    /// Hook oficial do Sunrise disparado no início e no fim de cada tick do
    /// servidor. Só agimos no fim do tick (`ServerTickEnd`), quando o mundo já
    /// avançou.
    ///
    /// - Na primeira chamada, sobe a JVM e executa `StardustLoader.init`.
    /// - Depois, lê posição e vida do primeiro jogador do servidor e repassa
    ///   o tick para o Java via `StardustLoader.dispatchPlayerTick`.
    /// - Sem jogador no servidor, o tick não é repassado, mas a JVM continua
    ///   inicializada (para o `game_start` dos mods Java já ter rodado).
    fn server_tick(&self, host: &mut dyn ServerHost, event: &mut ServerTickEvent<'_>) {
        if !matches!(event.phase, ServerTickPhase::ServerTickEnd { .. }) {
            return;
        }
        if let Err(err) = ensure_runtime() {
            eprintln!("[DustBridge] Aviso: JVM indisponível neste ambiente: {err}");
            return;
        }

        // Chave do dispatch = nome canônico do hook no catálogo (snake_case),
        // a mesma que `io.stainedust.api.hook.ServerTick.fire()` despacha no
        // Java (`DustApi.dispatch("server_tick")`) e que um mod registra com
        // `@DustHook("server_tick")`.
        //
        // Continue/Cancel: `dispatch_hook` devolve `true` = Continue (nenhum
        // mod cancelou) e `false` = Cancel. Se um mod cancelar o ServerTick,
        // não repassamos o tick ao Java neste ciclo.
        if !jni::dispatch_hook("server_tick") {
            return;
        }

        // O primeiro jogador real do servidor (em singleplayer é o dono do mundo).
        let players = host.players().server_players();
        let Some(player) = players.first().copied() else {
            return;
        };
        let entity = player.entity();

        // Nome do jogador, exposto ao Java via Host.getPlayerName().
        // A fonte do vanilla para o nome é o perfil de login do jogador:
        // `Players::profile_by_uuid` devolve o `GameProfile` e `GameProfile.name`
        // é o nome registrado. Sem perfil (ex.: registro offline não guardado)
        // o nome fica vazio, em vez de inventar um.
        let player_name = host
            .players()
            .profile_by_uuid(player.uuid())
            .map(|profile| profile.name.to_string())
            .unwrap_or_default();
        jni::set_player_name(player_name);

        // Posição atual do jogador (pés) lida pelo host do Sunrise.
        let Some([x, y, z]) = entity.position(host) else {
            return;
        };

        // Vida atual; se o host não expuser (ex.: entidade não viva), usa 20.
        let health = host
            .living(entity)
            .and_then(|living| living.health(host))
            .unwrap_or(20.0) as i32;

        // Número do tick do servidor (o mesmo que `ServerTickEvent` carrega).
        let tick = event.context.tick.get() as i64;

        // Atualiza o estado lido pelos métodos nativos e chama o Java.
        jni::dispatch_tick(x, y, z, health, tick);
    }

    /// Um jogador foi colocado no mundo e já está em
    /// `host.players().server_players()` — o "join message" do vanilla
    /// (NeoForge `PlayerEvent.PlayerLoggedInEvent`, hook `player_logged_in`).
    ///
    /// Dispara **uma vez por entrada de jogador**, no servidor, depois de o
    /// estado dele estar carregado: não é caminho quente, então a chamada JNI
    /// aqui não custa nada por tick.
    ///
    /// Contrato do catálogo: `listen`, `cancellable = false`. Mods Java podem
    /// ouvir o login, mas não cancelá-lo, por isso o retorno de
    /// `jni::dispatch_hook` é ignorado de propósito (`let _ =`).
    ///
    /// A chave `"player_logged_in"` é o nome canônico do hook (o campo `name`
    /// do catálogo, `hook:player_logged_in`): é a mesma string que
    /// `io.stainedust.api.hook.PlayerLoggedIn.fire()` usa no Java
    /// (`DustApi.dispatch("player_logged_in")`) e que um mod registra com
    /// `@DustHook("player_logged_in")`.
    fn player_logged_in(&self, _host: &mut dyn ServerHost, _event: &mut PlayerLoggedInEvent<'_>) {
        // Sem JVM não há mods Java para ouvir o login. Quem tenta subir a JVM
        // e avisa quando ela não está disponível é o `server_tick` (roda a
        // cada tick); aqui só nos calamos para não duplicar esse aviso.
        if ensure_runtime().is_err() {
            return;
        }
        // No Java, `StardustLoader.dispatchHook(String)` devolve
        // `CallbackInfo.isCancelled()`. Como `player_logged_in` não é
        // cancelável, o valor é irrelevante: o que importa é a chamada em si,
        // que percorre `DustApi.dispatch` e executa os listeners registrados
        // em `@DustHook("player_logged_in")`.
        // Limitação atual da ponte: `dispatchHook` só recebe o nome do hook,
        // sem argumentos — `player` (UUID) e `name` ainda não atravessam para
        // o Java; mods leem o estado pelos métodos nativos de `Host`.
        let _ = jni::dispatch_hook("player_logged_in");
    }

    /// `player` (`name`) foi admitido pelo servidor, mas ainda não foi colocado
    /// no mundo: nome, whitelist, ban e servidor cheio já passaram e o jogador
    /// tem lugar garantido, mas o estado salvo dele ainda não foi carregado
    /// (NeoForge `PlayerNegotiationEvent`; no Bukkit, `PlayerLoginEvent`).
    ///
    /// Dispara **uma vez por entrada de jogador**, no servidor, antes do
    /// `player_logged_in`: não é caminho quente, então a chamada JNI aqui não
    /// custa nada por tick.
    ///
    /// Contrato do catálogo: `cancel`, `cancellable = true`. É o primeiro hook
    /// da ponte que exercita o `Flow::Cancel` de verdade: se um mod Java
    /// cancelar, devolvemos `Flow::Cancel` e o jogo recusa a entrada — o jogador
    /// é desconectado e nada mais do join acontece (nem a mensagem de entrada
    /// do `player_logged_in`). Como o evento já pode estar cancelado por um mod
    /// nativo quando este listener roda, `Flow::Continue` aqui apenas mantém a
    /// decisão anterior: nunca limpamos um cancelamento alheio.
    ///
    /// A chave `"player_login"` é o nome canônico do hook (o campo `name` do
    /// catálogo): a mesma string que `io.stainedust.api.hook.PlayerLogin.fire()`
    /// usa no Java (`DustApi.dispatch("player_login")`) e que um mod registra
    /// com `@DustHook("player_login")`.
    ///
    /// Limitações atuais da ponte, as mesmas do `player_logged_in`:
    /// `dispatchHook` só recebe o nome do hook, então `player` (UUID) e `name`
    /// não atravessam para o Java (mods leem o estado pelos métodos nativos de
    /// `Host`), e o `reason` da recusa fica `None` — quem cancela produz a
    /// desconexão genérica ("Disconnected"). Uma exceção lançada por um listener
    /// Java é limpa e contada como cancelamento, como em todos os outros hooks
    /// desta ponte.
    fn player_login(&self, _host: &mut dyn ServerHost, _event: &mut PlayerLoginEvent<'_>) -> Flow {
        // Sem JVM não há mods Java para ouvir o login. Quem tenta subir a JVM e
        // avisa quando ela não está disponível é o `server_tick` (roda a cada
        // tick); aqui seguimos em frente para não recusar uma entrada só porque
        // o ambiente não tem JVM.
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        // Java `true` (cancelado) → `dispatch_hook` devolve `false` → Cancel.
        if !jni::dispatch_hook("player_login") {
            return Flow::Cancel;
        }
        Flow::Continue
    }

    /// Hook do lado do cliente executado antes do tick: permite que mods Java
    /// cancelem o processamento do tick no cliente via `Flow::Cancel`.
    fn client_tick_pre(&self, host: &mut dyn ClientHost, _event: &mut ClientTickPreEvent) {
        if let Err(err) = ensure_runtime() {
            if !LOGGED.load(Ordering::Relaxed) {
                eprintln!("[DustBridge] Aviso: JVM indisponível no cliente: {err}");
            }
            return;
        }
        // Chave canônica do hook (snake_case): `ClientTickPre.fire()` no Java
        // despacha `client_tick_pre`. `true` = Continue, `false` = Cancel —
        // cancelado, não seguimos processando o tick no cliente.
        if !jni::dispatch_hook("client_tick_pre") {
            return;
        }
        let _ = host;
    }

    /// Hook do lado do cliente: drena as mensagens pedidas pelos mods Java
    /// (via `Host.sendMessage`) e mostra cada uma na barra de ação (HUD).
    ///
    /// Também garante que a JVM esteja ativa no processo do cliente, para que
    /// mods Java possam rodar mesmo quando não há servidor local.
    fn client_tick_post(&self, host: &mut dyn ClientHost, _event: &mut ClientTickPostEvent) {
        if let Err(err) = ensure_runtime() {
            // Avisa uma vez; em ambientes sem JVM (ex.: cliente puro) não trava.
            if !LOGGED.load(Ordering::Relaxed) {
                eprintln!("[DustBridge] Aviso: JVM indisponível no cliente: {err}");
            }
            return;
        }

        // Chave canônica do hook (snake_case): `ClientTickPost.fire()` no Java
        // despacha `client_tick_post`. `true` = Continue, `false` = Cancel: se
        // um mod cancelar o ClientTickPost, não drenamos as mensagens neste
        // ciclo.
        if !jni::dispatch_hook("client_tick_post") {
            return;
        }

        // Mostra na barra de ação cada mensagem enfileirada pelo Java.
        for msg in jni::take_messages() {
            let _ = host.set_overlay_message(Text::literal(msg), false);
        }
    }
}
