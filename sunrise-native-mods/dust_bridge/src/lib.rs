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
    AddAttributeTooltipsEvent, AnvilCraftPostEvent, AnvilDamagedEvent, ArmPoseTransformEvent,
    BeaconStateChangeEvent, BiomeColorsEvent, BrewingFuelEvent, BrewingStartEvent,
    CalculatePlayerTurnEvent, CameraDistanceEvent, CameraPositionEvent, CameraSubmersionEvent,
    CameraTypeCycleEvent, CampfireStartEvent, CanPlayerSleepEvent, ChatSuggestionAppliedEvent,
    ClientBreakProgressEvent, ClientHost, ClientInformationUpdatedEvent, ClientPacketEvent,
    ClientPauseChangePostEvent, ClientPlayerChangeGameTypeEvent, ClientPlayerCloneEvent,
    ClientPlayerLoggingInEvent, ClientPlayerLoggingOutEvent, ClientStoppedEvent,
    ClientStoppingEvent, ClientTickPostEvent, ClientTickPreEvent, CompostItemEvent,
    ComputeCameraAnglesEvent, ComputeFogColorEvent, ComputeFovEvent, ComputeFovModifierEvent,
    ConsoleLineEvent, ConsumeEffectEvent, ContainedFluidEvent, ContentsChangedEvent,
    CrafterCraftEvent, CreeperIgniteEvent, CreeperPowerEvent, CustomizeChatOverlayEvent,
    DifficultyChangedEvent, DragonRespawnStageEvent, EnchantItemEvent, EndCrystalDestroyedEvent,
    EntitiesLoadEvent, EntitiesUnloadEvent, ExpBottleEvent, ExperienceOrbCanMergeEvent,
    ExplosionPrimeEvent, FireworkExplodeEvent, Flow, FluidTooltipEvent, FurnaceBurnEvent,
    FurnaceSmeltEvent, FurnaceStartSmeltEvent, GameRuleChangedEvent,
    GatherEffectScreenTooltipsEvent, GatherSkippedAttributeTooltipsEvent,
    GetEquipmentDropChanceEvent, GuiLayerPostEvent, HighlightTipEvent, Hooks,
    HopperInventorySearchEvent, HotbarAttackIndicatorProgressEvent, HumanoidSetupAnimEvent,
    HurtEnemyEvent, InputKeyEvent, ItemBarEvent, ItemCraftedEvent, ItemDecorationsEvent,
    ItemExpireEvent, ItemModelPropertyEvent, ItemPickedUpEvent, ItemPickedUpPostEvent,
    ItemSpawnEvent, ItemTooltipEvent, LeftClickEmptyEvent, LivingBreatheEvent,
    LivingConversionPostEvent, LivingDeathPostEvent, LivingEquipmentChangeEvent,
    MenuBackgroundEvent, MenuRemovedEvent, MenuSlotChangedEvent, MinecartPassEvent,
    MobEffectAddedEvent, ModContainerViewersEvent, ModelBakingCompletedEvent, MouseButtonPostEvent,
    MovementInputUpdateEvent, MusicEvent, OnEffectAddedEvent, PanelEvent, PlaySoundEvent,
    PlayerAdvancementDoneEvent, PlayerAdvancementProgressEvent, PlayerBedLeaveEvent,
    PlayerBrewedPotionEvent, PlayerBundleItemSelectEvent, PlayerChangeBeaconEffectEvent,
    PlayerChangedDimensionEvent, PlayerClientLoadedWorldEvent, PlayerCloneEvent,
    PlayerContainerCloseEvent, PlayerContainerOpenEvent, PlayerDeepSleepEvent, PlayerEggThrowEvent,
    PlayerElytraBoostEvent, PlayerEnchantItemEvent, PlayerFlowerPotManipulateEvent,
    PlayerFlyableFallEvent, PlayerInsertLecternBookEvent, PlayerInventoryChangedEvent,
    PlayerItemMendEvent, PlayerItemSmithedEvent, PlayerKickedEvent, PlayerLecternPageChangeEvent,
    PlayerLoadFromFileEvent, PlayerLoggedInEvent, PlayerLoggedOutEvent, PlayerLoginEvent,
    PlayerLoomPatternSelectEvent, PlayerMapFilledEvent, PlayerOpenSignEvent,
    PlayerPickupArrowEvent, PlayerPongEvent, PlayerRecipeBookClickEvent,
    PlayerRecipeBookSettingsChangeEvent, PlayerRespawnPositionEvent, PlayerRespawnedEvent,
    PlayerRiptideEvent, PlayerSaveToFileEvent, PlayerShieldDisableEvent, PlayerSprintEvent,
    PlayerStonecutterRecipeSelectEvent, PlayerSwapWithEquipmentSlotEvent,
    PlayerSwitchHotbarSlotPostEvent, PlayerTakeLecternBookEvent, PlayerTeleportedEvent,
    PlayerToggleSneakEvent, PortalCreateEvent, PotionBrewPostEvent, PotionSplashEvent,
    PrepareHopperTransferEvent, PrepareItemEnchantEvent, RaidSpawnWaveEvent, RaidStateChangeEvent,
    RecipeBookGhostEvent, RecipeBookPlaceEvent, RecipesReceivedEvent, RegisterBehaviorsEvent,
    RegisterConfigurationTasksEvent, RegisterGoalsEvent, ResourcePackStatusEvent,
    RightClickEmptyEvent, ScreenCharTypedPostEvent, ScreenClosingEvent, ScreenFilesDroppedEvent,
    ScreenInitPostEvent, ScreenMouseDraggedPostEvent, ScreenMouseScrolledPostEvent,
    ScreenPointerMotionEvent, ScreenPreeditPostEvent, SculkBloomEvent, ServerAboutToStartEvent,
    ServerHost, ServerStartedEvent, ServerStartingEvent, ServerStoppedEvent, ServerStoppingEvent,
    ServerTickEvent, ServerTickPhase, ServerTickRateChangedEvent, SetPlacedByEvent,
    ShaderParamsEvent, ShouldCauseReequipAnimationEvent, SpawnChangeEvent,
    SubmitCustomGeometryEvent, TargetHitEvent, Text, TextureAtlasStitchedEvent, TradeSelectEvent,
    VaultChangeStateEvent, VaultLootEvent, VehicleCreateEvent, VehicleDestroyEvent,
    VehicleMovedEvent, VisualsEvent, WhitelistStateUpdateEvent, WindowResizeEvent,
    WorldBorderBoundsChangeFinishEvent, WorldBorderBoundsChangedEvent,
    WorldBorderCenterChangedEvent, WorldSaveStartEvent, WorldSavedEvent, XpOrbTargetingEvent,
};

/// Caminho padrão dos JARs de runtime (`Dustapi.jar` e `Stardustloader.jar`)
/// no ambiente de desenvolvimento (Termux). Pode ser trocado pela variável
/// de ambiente `DUST_CLASSPATH`.
const DEFAULT_CLASSPATH: &str =
    "/root/dust-sim/dist/Dustapi.jar:/root/dust-sim/dist/Stardustloader.jar";

/// Pasta padrão onde o `Stardustloader.jar` procura mods `.jar` no ambiente
/// de desenvolvimento. Pode ser trocada pela variável de ambiente `DUST_MODS_DIR`.
const DEFAULT_MODS_DIR: &str = "dustmods";

/// Candidatos de pasta em armazenamento compartilhado do Android onde o
/// usuário pode colocar `Dustapi.jar`, `Stardustloader.jar` e `dustmods/`
/// sem precisar definir variáveis de ambiente. O bridge tenta cada um em
/// ordem e usa o primeiro que existir.
const SHARED_STORAGE_CANDIDATES: &[&str] = &[
    "/storage/emulated/0/StarlingPreview",
    "/storage/emulated/0/Starling",
    "/sdcard/StarlingPreview",
    "/sdcard/Starling",
];

/// Primeira pasta de armazenamento compartilhado que existe no aparelho,
/// ou `None` se nenhum candidato for encontrado.
fn shared_storage_dir() -> Option<String> {
    for cand in SHARED_STORAGE_CANDIDATES {
        if std::path::Path::new(cand).exists() {
            return Some(cand.to_string());
        }
    }
    None
}

/// No APK (Android) os arquivos vêm de `SUNRISE_PRIVATE`: os JARs ficam na
/// raiz dessa pasta e os mods Java na subpasta `dustmods/`. Quando
/// `SUNRISE_PRIVATE` não está definido (ou não tem os arquivos), tenta
/// armazenamento compartilhado antes de cair no padrão do Termux.
fn default_classpath() -> String {
    // 1. Variável de ambiente sempre vence.
    if let Ok(cp) = std::env::var("DUST_CLASSPATH").filter(|s| !s.is_empty()) {
        return cp;
    }
    // 2. SUNRISE_PRIVATE (privado do app no Android).
    if let Some(private) = std::env::var_os("SUNRISE_PRIVATE").filter(|s| !s.is_empty()) {
        let p = std::path::Path::new(&private);
        if p.join("Dustapi.jar").exists() || p.join("Stardustloader.jar").exists() {
            return format!(
                "{}:{}",
                p.join("Dustapi.jar").display(),
                p.join("Stardustloader.jar").display()
            );
        }
    }
    // 3. Armazenamento compartilhado (sem precisar de variável de ambiente).
    if let Some(shared) = shared_storage_dir() {
        let p = std::path::Path::new(&shared);
        if p.join("Dustapi.jar").exists() || p.join("Stardustloader.jar").exists() {
            return format!(
                "{}:{}",
                p.join("Dustapi.jar").display(),
                p.join("Stardustloader.jar").display()
            );
        }
    }
    // 4. Padrão do Termux.
    DEFAULT_CLASSPATH.to_string()
}

fn default_mods_dir() -> String {
    // Variável de ambiente sempre vence.
    if let Ok(dir) = std::env::var("DUST_MODS_DIR").filter(|s| !s.is_empty()) {
        return dir;
    }
    // SUNRISE_PRIVATE/dustmods (privado do app no Android).
    if let Some(private) = std::env::var_os("SUNRISE_PRIVATE").filter(|s| !s.is_empty()) {
        let dir = format!("{}/dustmods", private.to_string_lossy());
        if std::path::Path::new(&dir).exists() {
            return dir;
        }
    }
    // Armazenamento compartilhado/dustmods (sem precisar de variável).
    if let Some(shared) = shared_storage_dir() {
        let dir = format!("{}/dustmods", shared);
        if std::path::Path::new(&dir).exists() {
            return dir;
        }
    }
    // Padrão do Termux.
    DEFAULT_MODS_DIR.to_string()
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

    fn client_stopped(&self, host: &mut dyn ClientHost, _event: &mut ClientStoppedEvent) {
        if let Err(err) = ensure_runtime() {
            if !LOGGED.load(Ordering::Relaxed) {
                eprintln!("[DustBridge] Aviso: JVM indisponível no cliente: {err}");
            }
            return;
        }
        if !jni::dispatch_hook("client_stopped") {
            return;
        }
        let _ = host;
    }

    fn client_stopping(&self, host: &mut dyn ClientHost, _event: &mut ClientStoppingEvent) {
        if let Err(err) = ensure_runtime() {
            if !LOGGED.load(Ordering::Relaxed) {
                eprintln!("[DustBridge] Aviso: JVM indisponível no cliente: {err}");
            }
            return;
        }
        if !jni::dispatch_hook("client_stopping") {
            return;
        }
        let _ = host;
    }

    fn left_click_empty(&self, host: &mut dyn ClientHost, _event: &mut LeftClickEmptyEvent) {
        if let Err(err) = ensure_runtime() {
            return;
        }
        if !jni::dispatch_hook("left_click_empty") {
            return;
        }
        let _ = host;
    }

    fn model_baking_completed(
        &self,
        host: &mut dyn ClientHost,
        _event: &mut ModelBakingCompletedEvent,
    ) {
        if let Err(err) = ensure_runtime() {
            return;
        }
        if !jni::dispatch_hook("model_baking_completed") {
            return;
        }
        let _ = host;
    }

    fn server_tick_rate_changed(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut ServerTickRateChangedEvent,
    ) {
        if let Err(err) = ensure_runtime() {
            return;
        }
        if !jni::dispatch_hook("server_tick_rate_changed") {
            return;
        }
        let _ = host;
    }

    fn add_attribute_tooltips(
        &self,
        host: &dyn ClientHost,
        event: &mut AddAttributeTooltipsEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("add_attribute_tooltips");
        let _ = host;
    }

    fn anvil_craft_post(&self, host: &mut dyn ServerHost, _event: &mut AnvilCraftPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("anvil_craft_post");
        let _ = host;
    }

    fn anvil_damaged(&self, host: &mut dyn ServerHost, _event: &mut AnvilDamagedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("anvil_damaged");
        let _ = host;
    }

    fn arm_pose_transform(&self, host: &dyn ClientHost, event: &mut ArmPoseTransformEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("arm_pose_transform");
        let _ = host;
    }

    fn beacon_state_change(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut BeaconStateChangeEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("beacon_state_change");
        let _ = host;
    }

    fn biome_colors(&self, host: &dyn ClientHost, event: &mut BiomeColorsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("biome_colors");
        let _ = host;
    }

    fn brewing_fuel(&self, host: &mut dyn ServerHost, _event: &mut BrewingFuelEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("brewing_fuel");
        let _ = host;
    }

    fn brewing_start(&self, host: &mut dyn ServerHost, _event: &mut BrewingStartEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("brewing_start");
        let _ = host;
    }

    fn calculate_player_turn(&self, host: &dyn ClientHost, event: &mut CalculatePlayerTurnEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("calculate_player_turn");
        let _ = host;
    }

    fn camera_distance(&self, host: &dyn ClientHost, event: &mut CameraDistanceEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("camera_distance");
        let _ = host;
    }

    fn camera_position(&self, host: &dyn ClientHost, event: &mut CameraPositionEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("camera_position");
        let _ = host;
    }

    fn camera_submersion(&self, host: &dyn ClientHost, event: &mut CameraSubmersionEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("camera_submersion");
        let _ = host;
    }

    fn camera_type_cycle(&self, host: &mut dyn ClientHost, _event: &mut CameraTypeCycleEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("camera_type_cycle");
        let _ = host;
    }

    fn campfire_start(&self, host: &mut dyn ServerHost, _event: &mut CampfireStartEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("campfire_start");
        let _ = host;
    }

    fn can_player_sleep(&self, host: &mut dyn ServerHost, _event: &mut CanPlayerSleepEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("can_player_sleep");
        let _ = host;
    }

    fn chat_suggestion_applied(
        &self,
        host: &dyn ClientHost,
        event: &mut ChatSuggestionAppliedEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("chat_suggestion_applied");
        let _ = host;
    }

    fn client_break_progress(
        &self,
        host: &dyn ClientHost,
        event: &mut ClientBreakProgressEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_break_progress");
        let _ = host;
    }

    fn client_information_updated(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut ClientInformationUpdatedEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_information_updated");
        let _ = host;
    }

    fn client_packet(&self, host: &mut dyn ClientHost, _event: &mut ClientPacketEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_packet");
        let _ = host;
    }

    fn client_pause_change_post(
        &self,
        host: &mut dyn ClientHost,
        event: &mut ClientPauseChangePostEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_pause_change_post");
        let _ = host;
    }

    fn client_player_change_game_type(
        &self,
        host: &mut dyn ClientHost,
        event: &mut ClientPlayerChangeGameTypeEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_player_change_game_type");
        let _ = host;
    }

    fn client_player_clone(&self, host: &mut dyn ClientHost, event: &mut ClientPlayerCloneEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_player_clone");
        let _ = host;
    }

    fn client_player_logging_in(
        &self,
        host: &mut dyn ClientHost,
        event: &mut ClientPlayerLoggingInEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_player_logging_in");
        let _ = host;
    }

    fn client_player_logging_out(
        &self,
        host: &mut dyn ClientHost,
        event: &mut ClientPlayerLoggingOutEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_player_logging_out");
        let _ = host;
    }

    fn compost_item(&self, host: &mut dyn ServerHost, _event: &mut CompostItemEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("compost_item");
        let _ = host;
    }

    fn compute_camera_angles(&self, host: &dyn ClientHost, event: &mut ComputeCameraAnglesEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("compute_camera_angles");
        let _ = host;
    }

    fn compute_fog_color(&self, host: &dyn ClientHost, event: &mut ComputeFogColorEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("compute_fog_color");
        let _ = host;
    }

    fn compute_fov(&self, host: &dyn ClientHost, event: &mut ComputeFovEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("compute_fov");
        let _ = host;
    }

    fn compute_fov_modifier(&self, host: &dyn ClientHost, event: &mut ComputeFovModifierEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("compute_fov_modifier");
        let _ = host;
    }

    fn console_line(&self, host: &mut dyn ServerHost, _event: &mut ConsoleLineEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("console_line");
        let _ = host;
    }

    fn consume_effect(&self, host: &mut dyn ServerHost, _event: &mut ConsumeEffectEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("consume_effect");
        let _ = host;
    }

    fn contained_fluid(&self, host: &dyn ClientHost, event: &mut ContainedFluidEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("contained_fluid");
        let _ = host;
    }

    fn contents_changed(&self, host: &mut dyn ServerHost, event: &mut ContentsChangedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("contents_changed");
        let _ = host;
    }

    fn crafter_craft(&self, host: &mut dyn ServerHost, _event: &mut CrafterCraftEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("crafter_craft");
        let _ = host;
    }

    fn creeper_ignite(&self, host: &mut dyn ServerHost, _event: &mut CreeperIgniteEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("creeper_ignite");
        let _ = host;
    }

    fn creeper_power(&self, host: &mut dyn ServerHost, event: &mut CreeperPowerEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("creeper_power");
        let _ = host;
    }

    fn customize_chat_overlay(
        &self,
        host: &mut dyn ClientHost,
        event: &mut CustomizeChatOverlayEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("customize_chat_overlay");
        let _ = host;
    }

    fn difficulty_changed(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut DifficultyChangedEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("difficulty_changed");
        let _ = host;
    }

    fn dragon_respawn_stage(&self, host: &mut dyn ServerHost, event: &mut DragonRespawnStageEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("dragon_respawn_stage");
        let _ = host;
    }

    fn enchant_item(&self, host: &mut dyn ServerHost, _event: &mut EnchantItemEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("enchant_item");
        let _ = host;
    }

    fn end_crystal_destroyed(
        &self,
        host: &mut dyn ServerHost,
        event: &mut EndCrystalDestroyedEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("end_crystal_destroyed");
        let _ = host;
    }

    fn entities_load(&self, host: &mut dyn ServerHost, _event: &mut EntitiesLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entities_load");
        let _ = host;
    }

    fn entities_unload(&self, host: &mut dyn ServerHost, _event: &mut EntitiesUnloadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entities_unload");
        let _ = host;
    }

    fn exp_bottle(&self, host: &mut dyn ServerHost, event: &mut ExpBottleEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("exp_bottle");
        let _ = host;
    }

    fn experience_orb_can_merge(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut ExperienceOrbCanMergeEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("experience_orb_can_merge");
        let _ = host;
    }

    fn explosion_prime(&self, host: &mut dyn ServerHost, event: &mut ExplosionPrimeEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("explosion_prime");
        let _ = host;
    }

    fn firework_explode(&self, host: &mut dyn ServerHost, event: &mut FireworkExplodeEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("firework_explode");
        let _ = host;
    }

    fn fluid_tooltip(&self, host: &dyn ClientHost, event: &mut FluidTooltipEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("fluid_tooltip");
        let _ = host;
    }

    fn furnace_burn(&self, host: &mut dyn ServerHost, _event: &mut FurnaceBurnEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("furnace_burn");
        let _ = host;
    }

    fn furnace_smelt(&self, host: &mut dyn ServerHost, _event: &mut FurnaceSmeltEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("furnace_smelt");
        let _ = host;
    }

    fn furnace_start_smelt(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut FurnaceStartSmeltEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("furnace_start_smelt");
        let _ = host;
    }

    fn game_rule_changed(&self, host: &mut dyn ServerHost, _event: &mut GameRuleChangedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("game_rule_changed");
        let _ = host;
    }

    fn gather_effect_screen_tooltips(
        &self,
        host: &dyn ClientHost,
        event: &mut GatherEffectScreenTooltipsEvent<'_, '_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("gather_effect_screen_tooltips");
        let _ = host;
    }

    fn gather_skipped_attribute_tooltips(
        &self,
        host: &dyn ClientHost,
        event: &mut GatherSkippedAttributeTooltipsEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("gather_skipped_attribute_tooltips");
        let _ = host;
    }

    fn get_equipment_drop_chance(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut GetEquipmentDropChanceEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("get_equipment_drop_chance");
        let _ = host;
    }

    fn gui_layer_post(&self, host: &dyn ClientHost, event: &mut GuiLayerPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("gui_layer_post");
        let _ = host;
    }

    fn highlight_tip(&self, host: &dyn ClientHost, event: &mut HighlightTipEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("highlight_tip");
        let _ = host;
    }

    fn hopper_inventory_search(
        &self,
        host: &mut dyn ServerHost,
        event: &mut HopperInventorySearchEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("hopper_inventory_search");
        let _ = host;
    }

    fn hotbar_attack_indicator_progress(
        &self,
        host: &dyn ClientHost,
        event: &mut HotbarAttackIndicatorProgressEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("hotbar_attack_indicator_progress");
        let _ = host;
    }

    fn humanoid_setup_anim(&self, host: &dyn ClientHost, event: &mut HumanoidSetupAnimEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("humanoid_setup_anim");
        let _ = host;
    }

    fn hurt_enemy(&self, host: &mut dyn ServerHost, _event: &mut HurtEnemyEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("hurt_enemy");
        let _ = host;
    }

    fn input_key(&self, host: &mut dyn ClientHost, _event: &mut InputKeyEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("input_key");
        let _ = host;
    }

    fn item_bar(&self, host: &dyn ClientHost, event: &mut ItemBarEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_bar");
        let _ = host;
    }

    fn item_crafted(&self, host: &mut dyn ServerHost, _event: &mut ItemCraftedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_crafted");
        let _ = host;
    }

    fn item_decorations(&self, host: &dyn ClientHost, event: &mut ItemDecorationsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_decorations");
        let _ = host;
    }

    fn item_expire(&self, host: &mut dyn ServerHost, event: &mut ItemExpireEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_expire");
        let _ = host;
    }

    fn item_model_property(&self, host: &dyn ClientHost, event: &mut ItemModelPropertyEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_model_property");
        let _ = host;
    }

    fn item_picked_up(&self, host: &mut dyn ServerHost, _event: &mut ItemPickedUpEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_picked_up");
        let _ = host;
    }

    fn item_picked_up_post(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut ItemPickedUpPostEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_picked_up_post");
        let _ = host;
    }

    fn item_spawn(&self, host: &mut dyn ServerHost, _event: &mut ItemSpawnEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_spawn");
        let _ = host;
    }

    fn item_tooltip(&self, host: &dyn ClientHost, event: &mut ItemTooltipEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_tooltip");
        let _ = host;
    }

    fn living_breathe(&self, host: &mut dyn ServerHost, event: &mut LivingBreatheEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_breathe");
        let _ = host;
    }

    fn living_conversion_post(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut LivingConversionPostEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_conversion_post");
        let _ = host;
    }

    fn living_death_post(&self, host: &mut dyn ServerHost, _event: &mut LivingDeathPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_death_post");
        let _ = host;
    }

    fn living_equipment_change(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut LivingEquipmentChangeEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_equipment_change");
        let _ = host;
    }

    fn menu_background(&self, host: &dyn ClientHost, event: &mut MenuBackgroundEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("menu_background");
        let _ = host;
    }

    fn menu_removed(&self, host: &mut dyn ServerHost, _event: &mut MenuRemovedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("menu_removed");
        let _ = host;
    }

    fn menu_slot_changed(&self, host: &mut dyn ServerHost, _event: &mut MenuSlotChangedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("menu_slot_changed");
        let _ = host;
    }

    fn minecart_pass(&self, host: &mut dyn ServerHost, event: &mut MinecartPassEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("minecart_pass");
        let _ = host;
    }

    fn mob_effect_added(&self, host: &mut dyn ServerHost, _event: &mut MobEffectAddedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("mob_effect_added");
        let _ = host;
    }

    fn mod_container_viewers(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut ModContainerViewersEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("mod_container_viewers");
        let _ = host;
    }

    fn mouse_button_post(&self, host: &mut dyn ClientHost, event: &mut MouseButtonPostEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("mouse_button_post");
        let _ = host;
    }

    fn movement_input_update(
        &self,
        host: &dyn ClientHost,
        event: &mut MovementInputUpdateEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("movement_input_update");
        let _ = host;
    }

    fn music(&self, host: &dyn ClientHost, event: &mut MusicEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("music");
        let _ = host;
    }

    fn on_effect_added(&self, host: &mut dyn ServerHost, event: &mut OnEffectAddedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("on_effect_added");
        let _ = host;
    }

    fn panel_event(&self, host: &mut dyn ClientHost, _event: &mut PanelEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("panel_event");
        let _ = host;
    }

    fn play_sound(&self, host: &mut dyn ClientHost, _event: &mut PlaySoundEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("play_sound");
        let _ = host;
    }

    fn player_advancement_done(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerAdvancementDoneEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_advancement_done");
        let _ = host;
    }

    fn player_advancement_progress(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerAdvancementProgressEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_advancement_progress");
        let _ = host;
    }

    fn player_bed_leave(&self, host: &mut dyn ServerHost, _event: &mut PlayerBedLeaveEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_bed_leave");
        let _ = host;
    }

    fn player_brewed_potion(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerBrewedPotionEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_brewed_potion");
        let _ = host;
    }

    fn player_bundle_item_select(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerBundleItemSelectEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_bundle_item_select");
        let _ = host;
    }

    fn player_change_beacon_effect(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerChangeBeaconEffectEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_change_beacon_effect");
        let _ = host;
    }

    fn player_changed_dimension(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerChangedDimensionEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_changed_dimension");
        let _ = host;
    }

    fn player_client_loaded_world(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerClientLoadedWorldEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_client_loaded_world");
        let _ = host;
    }

    fn player_clone(&self, host: &mut dyn ServerHost, _event: &mut PlayerCloneEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_clone");
        let _ = host;
    }

    fn player_container_close(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerContainerCloseEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_container_close");
        let _ = host;
    }

    fn player_container_open(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerContainerOpenEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_container_open");
        let _ = host;
    }

    fn player_deep_sleep(&self, host: &mut dyn ServerHost, _event: &mut PlayerDeepSleepEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_deep_sleep");
        let _ = host;
    }

    fn player_egg_throw(&self, host: &mut dyn ServerHost, _event: &mut PlayerEggThrowEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_egg_throw");
        let _ = host;
    }

    fn player_elytra_boost(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerElytraBoostEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_elytra_boost");
        let _ = host;
    }

    fn player_enchant_item(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerEnchantItemEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_enchant_item");
        let _ = host;
    }

    fn player_flower_pot_manipulate(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerFlowerPotManipulateEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_flower_pot_manipulate");
        let _ = host;
    }

    fn player_flyable_fall(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerFlyableFallEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_flyable_fall");
        let _ = host;
    }

    fn player_insert_lectern_book(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerInsertLecternBookEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_insert_lectern_book");
        let _ = host;
    }

    fn player_inventory_changed(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerInventoryChangedEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_inventory_changed");
        let _ = host;
    }

    fn player_item_mend(&self, host: &mut dyn ServerHost, _event: &mut PlayerItemMendEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_item_mend");
        let _ = host;
    }

    fn player_item_smithed(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerItemSmithedEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_item_smithed");
        let _ = host;
    }

    fn player_kicked(&self, host: &mut dyn ServerHost, _event: &mut PlayerKickedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_kicked");
        let _ = host;
    }

    fn player_lectern_page_change(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerLecternPageChangeEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_lectern_page_change");
        let _ = host;
    }

    fn player_load_from_file(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerLoadFromFileEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_load_from_file");
        let _ = host;
    }

    fn player_logged_out(&self, host: &mut dyn ServerHost, _event: &mut PlayerLoggedOutEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_logged_out");
        let _ = host;
    }

    fn player_loom_pattern_select(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerLoomPatternSelectEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_loom_pattern_select");
        let _ = host;
    }

    fn player_map_filled(&self, host: &mut dyn ServerHost, _event: &mut PlayerMapFilledEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_map_filled");
        let _ = host;
    }

    fn player_open_sign(&self, host: &mut dyn ServerHost, _event: &mut PlayerOpenSignEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_open_sign");
        let _ = host;
    }

    fn player_pickup_arrow(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerPickupArrowEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_pickup_arrow");
        let _ = host;
    }

    fn player_pong(&self, host: &mut dyn ServerHost, _event: &mut PlayerPongEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_pong");
        let _ = host;
    }

    fn player_recipe_book_click(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerRecipeBookClickEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_recipe_book_click");
        let _ = host;
    }

    fn player_recipe_book_settings_change(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerRecipeBookSettingsChangeEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_recipe_book_settings_change");
        let _ = host;
    }

    fn player_respawn_position(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerRespawnPositionEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_respawn_position");
        let _ = host;
    }

    fn player_respawned(&self, host: &mut dyn ServerHost, _event: &mut PlayerRespawnedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_respawned");
        let _ = host;
    }

    fn player_riptide(&self, host: &mut dyn ServerHost, _event: &mut PlayerRiptideEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_riptide");
        let _ = host;
    }

    fn player_save_to_file(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerSaveToFileEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_save_to_file");
        let _ = host;
    }

    fn player_shield_disable(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerShieldDisableEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_shield_disable");
        let _ = host;
    }

    fn player_sprint(&self, host: &mut dyn ServerHost, _event: &mut PlayerSprintEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_sprint");
        let _ = host;
    }

    fn player_stonecutter_recipe_select(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerStonecutterRecipeSelectEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_stonecutter_recipe_select");
        let _ = host;
    }

    fn player_swap_with_equipment_slot(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerSwapWithEquipmentSlotEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_swap_with_equipment_slot");
        let _ = host;
    }

    fn player_switch_hotbar_slot_post(
        &self,
        host: &mut dyn ServerHost,
        event: &mut PlayerSwitchHotbarSlotPostEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_switch_hotbar_slot_post");
        let _ = host;
    }

    fn player_take_lectern_book(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerTakeLecternBookEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_take_lectern_book");
        let _ = host;
    }

    fn player_teleported(&self, host: &mut dyn ServerHost, _event: &mut PlayerTeleportedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_teleported");
        let _ = host;
    }

    fn player_toggle_sneak(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PlayerToggleSneakEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_toggle_sneak");
        let _ = host;
    }

    fn portal_create(&self, host: &mut dyn ServerHost, _event: &mut PortalCreateEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("portal_create");
        let _ = host;
    }

    fn potion_brew_post(&self, host: &mut dyn ServerHost, event: &mut PotionBrewPostEvent<'_, '_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("potion_brew_post");
        let _ = host;
    }

    fn potion_splash(&self, host: &mut dyn ServerHost, _event: &mut PotionSplashEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("potion_splash");
        let _ = host;
    }

    fn prepare_hopper_transfer(
        &self,
        host: &mut dyn ServerHost,
        event: &mut PrepareHopperTransferEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("prepare_hopper_transfer");
        let _ = host;
    }

    fn prepare_item_enchant(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut PrepareItemEnchantEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("prepare_item_enchant");
        let _ = host;
    }

    fn raid_spawn_wave(&self, host: &mut dyn ServerHost, event: &mut RaidSpawnWaveEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("raid_spawn_wave");
        let _ = host;
    }

    fn raid_state_change(&self, host: &mut dyn ServerHost, _event: &mut RaidStateChangeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("raid_state_change");
        let _ = host;
    }

    fn recipe_book_ghost(&self, host: &dyn ClientHost, event: &mut RecipeBookGhostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("recipe_book_ghost");
        let _ = host;
    }

    fn recipe_book_place(&self, host: &mut dyn ServerHost, _event: &mut RecipeBookPlaceEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("recipe_book_place");
        let _ = host;
    }

    fn recipes_received(&self, host: &mut dyn ClientHost, _event: &mut RecipesReceivedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("recipes_received");
        let _ = host;
    }

    fn register_behaviors(
        &self,
        host: &mut dyn ServerHost,
        event: &mut RegisterBehaviorsEvent<'_, '_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_behaviors");
        let _ = host;
    }

    fn register_configuration_tasks(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut RegisterConfigurationTasksEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_configuration_tasks");
        let _ = host;
    }

    fn register_goals(&self, host: &mut dyn ServerHost, event: &mut RegisterGoalsEvent<'_, '_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_goals");
        let _ = host;
    }

    fn resource_pack_status(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut ResourcePackStatusEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("resource_pack_status");
        let _ = host;
    }

    fn right_click_empty(&self, host: &mut dyn ClientHost, event: &mut RightClickEmptyEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("right_click_empty");
        let _ = host;
    }

    fn screen_char_typed_post(
        &self,
        host: &mut dyn ClientHost,
        _event: &mut ScreenCharTypedPostEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_char_typed_post");
        let _ = host;
    }

    fn screen_closing(&self, host: &dyn ClientHost, event: &mut ScreenClosingEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_closing");
        let _ = host;
    }

    fn screen_files_dropped(&self, host: &dyn ClientHost, event: &mut ScreenFilesDroppedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_files_dropped");
        let _ = host;
    }

    fn screen_init_post(&self, host: &dyn ClientHost, event: &mut ScreenInitPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_init_post");
        let _ = host;
    }

    fn screen_mouse_dragged_post(
        &self,
        host: &mut dyn ClientHost,
        _event: &mut ScreenMouseDraggedPostEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_mouse_dragged_post");
        let _ = host;
    }

    fn screen_mouse_scrolled_post(
        &self,
        host: &mut dyn ClientHost,
        _event: &mut ScreenMouseScrolledPostEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_mouse_scrolled_post");
        let _ = host;
    }

    fn screen_pointer_motion(
        &self,
        host: &dyn ClientHost,
        event: &mut ScreenPointerMotionEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_pointer_motion");
        let _ = host;
    }

    fn screen_preedit_post(&self, host: &dyn ClientHost, event: &mut ScreenPreeditPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_preedit_post");
        let _ = host;
    }

    fn sculk_bloom(&self, host: &mut dyn ServerHost, _event: &mut SculkBloomEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("sculk_bloom");
        let _ = host;
    }

    fn server_about_to_start(
        &self,
        host: &mut dyn ServerHost,
        event: &mut ServerAboutToStartEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("server_about_to_start");
        let _ = host;
    }

    fn server_started(&self, host: &mut dyn ServerHost, event: &mut ServerStartedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("server_started");
        let _ = host;
    }

    fn server_starting(&self, host: &mut dyn ServerHost, event: &mut ServerStartingEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("server_starting");
        let _ = host;
    }

    fn server_stopped(&self, host: &mut dyn ServerHost, event: &mut ServerStoppedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("server_stopped");
        let _ = host;
    }

    fn server_stopping(&self, host: &mut dyn ServerHost, event: &mut ServerStoppingEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("server_stopping");
        let _ = host;
    }

    fn set_placed_by(&self, host: &mut dyn ServerHost, _event: &mut SetPlacedByEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("set_placed_by");
        let _ = host;
    }

    fn shader_params(&self, host: &dyn ClientHost, event: &mut ShaderParamsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("shader_params");
        let _ = host;
    }

    fn should_cause_reequip_animation(
        &self,
        host: &dyn ClientHost,
        event: &mut ShouldCauseReequipAnimationEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("should_cause_reequip_animation");
        let _ = host;
    }

    fn spawn_change(&self, host: &mut dyn ServerHost, _event: &mut SpawnChangeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("spawn_change");
        let _ = host;
    }

    fn submit_custom_geometry(
        &self,
        host: &dyn ClientHost,
        event: &mut SubmitCustomGeometryEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("submit_custom_geometry");
        let _ = host;
    }

    fn target_hit(&self, host: &mut dyn ServerHost, _event: &mut TargetHitEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("target_hit");
        let _ = host;
    }

    fn texture_atlas_stitched(
        &self,
        host: &mut dyn ClientHost,
        event: &mut TextureAtlasStitchedEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("texture_atlas_stitched");
        let _ = host;
    }

    fn trade_select(&self, host: &mut dyn ServerHost, _event: &mut TradeSelectEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("trade_select");
        let _ = host;
    }

    fn vault_change_state(
        &self,
        host: &mut dyn ServerHost,
        _event: &mut VaultChangeStateEvent<'_>,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("vault_change_state");
        let _ = host;
    }

    fn vault_loot(&self, host: &mut dyn ServerHost, _event: &mut VaultLootEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("vault_loot");
        let _ = host;
    }

    fn vehicle_create(&self, host: &mut dyn ServerHost, _event: &mut VehicleCreateEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("vehicle_create");
        let _ = host;
    }

    fn vehicle_destroy(&self, host: &mut dyn ServerHost, _event: &mut VehicleDestroyEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("vehicle_destroy");
        let _ = host;
    }

    fn vehicle_moved(&self, host: &mut dyn ServerHost, _event: &mut VehicleMovedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("vehicle_moved");
        let _ = host;
    }

    fn visuals(&self, host: &dyn ClientHost, event: &mut VisualsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("visuals");
        let _ = host;
    }

    fn whitelist_state_update(
        &self,
        host: &mut dyn ServerHost,
        event: &mut WhitelistStateUpdateEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("whitelist_state_update");
        let _ = host;
    }

    fn window_resize(&self, host: &mut dyn ClientHost, event: &mut WindowResizeEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("window_resize");
        let _ = host;
    }

    fn world_border_bounds_change_finish(
        &self,
        host: &mut dyn ServerHost,
        event: &mut WorldBorderBoundsChangeFinishEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("world_border_bounds_change_finish");
        let _ = host;
    }

    fn world_border_bounds_changed(
        &self,
        host: &mut dyn ServerHost,
        event: &mut WorldBorderBoundsChangedEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("world_border_bounds_changed");
        let _ = host;
    }

    fn world_border_center_changed(
        &self,
        host: &mut dyn ServerHost,
        event: &mut WorldBorderCenterChangedEvent,
    ) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("world_border_center_changed");
        let _ = host;
    }

    fn world_save_start(&self, host: &mut dyn ServerHost, event: &mut WorldSaveStartEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("world_save_start");
        let _ = host;
    }

    fn world_saved(&self, host: &mut dyn ServerHost, event: &mut WorldSavedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("world_saved");
        let _ = host;
    }

    fn xp_orb_targeting(&self, host: &mut dyn ServerHost, _event: &mut XpOrbTargetingEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("xp_orb_targeting");
        let _ = host;
    }
}
