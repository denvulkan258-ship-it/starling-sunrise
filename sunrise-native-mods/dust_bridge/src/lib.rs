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
mod commands;
mod handles;
mod hook_returns;
mod parts;
mod generated;

use std::sync::atomic::{AtomicBool, Ordering};

use mod_api::{
    AnimalTameEvent, AnvilCraftPreEvent, AttackEntityEvent, BabyEntitySpawnEvent,
    BellRingEvent, BlockBurnEvent, BlockDropsEvent, LevelHost, Registrar, RegistrationContext,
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
    MovementInputUpdateEvent, MusicEvent, OnEffectAddedEvent, PanelEventEvent, PlaySoundEvent,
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
    AddClientReloadListenersEvent, AddPackFindersEvent, AddSectionGeometryEvent, AddServerReloadListenersEvent,
    AlterGroundEvent, AnvilUpdateEvent, ArmorHurtEvent, ArmorStandManipulateEvent,
    ArrowLooseEvent, ArrowNockEvent, BlockBreakProgressUpdateEvent, BlockChangedEvent,
    BlockCookEvent, BlockDamageAbortEvent, BlockDispenseArmorEvent, BlockEntityTypeAddBlocksEvent,
    BlockFadeEvent, BlockFailedDispenseEvent, BlockFormEvent, BlockGrowFeatureEvent,
    BlockHighlightEvent, BlockIgniteEvent, BlockInteractionRangeEvent, BlockLockCheckEvent,
    BlockReceiveGameEvent, BlockShearEntityEvent, BlockSpreadEvent, BlockToolModificationEvent,
    BlocksEvent, BonemealEvent, BreakBlockEvent, BroadcastMessageEvent,
    BucketEmptyEvent, BuildCreativeModeTabContentsEvent, CauldronLevelChangedEvent, ChatRecipientEvent,
    ChunkDataLoadEvent, ChunkDataSaveEvent, ChunkDiskHost, ChunkLoadEvent,
    ChunkSentEvent, ChunkTicketLevelUpdatedEvent, ChunkUnloadEvent, ChunkUnwatchEvent,
    ChunkWatchEvent, ClientAttackTargetEvent, ClientBlockChangedEvent, ClientChatEvent,
    ClientChatReceivedEvent, ClientChunkLoadEvent, ClientChunkUnloadEvent, ClientLevelLoadEvent,
    ClientLevelUnloadEvent, ClientMiningPredictEvent, ClientPacketSendEvent, ClientParticleAddEvent,
    ClientPauseChangePreEvent, ClientPickEvent, ClientReloadHost, ClientReloadListenerContext,
    ClientResourcesReloadedEvent, ClientSetupContext, ClientSetupEvent, ClientTakeItemEntityEvent,
    ComponentHoverEvent, ComponentTypesEvent, ContainerLootFilledEvent, ContainerOpenedEvent,
    CreateFluidSourceEvent, CreateSkullModelsEvent, CreateSpawnPositionEvent, CreativeSlotEvent,
    CriticalHitEvent, CropGrowPostEvent, CropGrowPreEvent, CustomClickActionEvent,
    CustomizeBossEventProgressEvent, DataLoadContext, DataMapsUpdatedEvent, DataPackFilesEvent,
    DatapackSyncEvent, DefaultComponentsBoundEvent, DragonFightTickEvent, EffectParticleModificationEvent,
    EmissiveEvent, EnchantedBlockLootEvent, EnchantedEntityLootEvent, EnchantmentLevelSetEvent,
    EnderEntityTeleportEvent, EnderPearlTeleportEvent, EndermanAngerEvent, EntityBreakDoorEvent,
    EntityBreedEvent, EntityChangeBlockEvent, EntityChangeBlockPreEvent, EntityConstructingEvent,
    EntityDropItemEvent, EntityEnterBlockEvent, EntityEnterLoveModeEvent, EntityEnteringSectionEvent,
    EntityInteractSpecificEvent, EntityInvulnerabilityCheckEvent, EntityJoinLevelEvent, EntityLeaveLevelEvent,
    EntityMobGriefingEvent, EntityMountEvent, EntityMoveEvent, EntityOutlineEvent,
    EntityPlaceEvent, EntityPortalEvent, EntityPoseChangeEvent, EntitySizeEvent,
    EntityStruckByLightningEvent, EntityTameEvent, EntityTeleportEvent, EntityTickPostEvent,
    EntityTickPreEvent, EntityToggleGlideEvent, EntityTravelToDimensionEvent, EntityUnleashEvent,
    ExperienceOrbMergeEvent, ExplosionDetonateEvent, ExplosionKnockbackEvent, ExplosionStartEvent,
    ExtendPoiTypesEvent, ExtractBlockScreenEffectEvent, FarmlandTrampleEvent, FillBucketEvent,
    FinalizeSpawnEvent, FlipFrameEvent, FluidFlowEvent, FluidLevelChangeEvent,
    FluidPassageEvent, FluidPlaceBlockEvent, FluidTickEvent, FoodLevelChangedEvent,
    FrameGraphSetupEvent, FramerateLimitEvent, GameShuttingDownEvent, GazeDisguiseEvent,
    GetEnchantmentLevelEvent, GrindstonePlaceEvent, GrindstoneTakeEvent, GuiLayerPreEvent,
    HangingBreakEvent, HangingPlaceEvent, HitHost, HopperPickupItemEvent,
    Host, HostSide, InteractionKeyMappingTriggeredEvent, InventoryBlockStartEvent,
    InventoryMoveItemEvent, IsValidBookShelfEvent, ItemAttributeModifierEvent, ItemConsumptionTeleportEvent,
    ItemSmeltedEvent, ItemTossEvent, ItemsEvent, KeyMappingPreEvent,
    LeavesDecayEvent, LeftClickBlockEvent, LevelLoadEvent, LevelRandomHost,
    LevelSaveEvent, LevelSide, LevelTickPostEvent, LevelTickPreEvent,
    LevelUnloadEvent, LightningStrikeEvent, LivingChangeTargetEvent, LivingConversionPreEvent,
    LivingDamagePostEvent, LivingDamagePreEvent, LivingDeathEvent, LivingDeathMessageEvent,
    LivingDeathProtectionEvent, LivingDestroyBlockEvent, LivingDropsEvent, LivingDrownEvent,
    LivingEntityUseItemFinishEvent, LivingEntityUseItemStartEvent, LivingEntityUseItemStopEvent, LivingEntityUseItemTickEvent,
    LivingExperienceDropEvent, LivingFallEvent, LivingFlyingSpeedEvent, LivingGetProjectileEvent,
    LivingHealEvent, LivingIncomingDamageEvent, LivingJumpEvent, LivingJumpPowerEvent,
    LivingKnockbackEvent, LivingModelPosedEvent, LivingShieldBlockEvent, LivingSpeedEvent,
    LivingTravelEvent, LivingTravelMovedEvent, LivingUseTotemEvent, LivingVisibilityEvent,
    LoopContext, LootDropsEvent, LootTableLoadEvent, MapDecorationTypesEvent,
    MapDecorationsEvent, MenuLinksEvent, MobDespawnEvent, MobEffectExpiredEvent,
    MobEffectRemoveEvent, MobSpawnPlacementCheckEvent, MobSpawnPositionCheckEvent, MobSplitEvent,
    ModMismatchEvent, ModifyCustomSpawnersEvent, ModifyDefaultComponentsEvent, MoistureChangeEvent,
    MouseButtonPreEvent, MouseScrollingEvent, MusicLayersEvent, NeighborNotifyEvent,
    NoteBlockChangeEvent, NoteBlockPlayEvent, PackDiscoveryContext, PermissionsChangedEvent,
    PickupXpEvent, PistonPostEvent, PistonPreEvent, PlayLevelSoundAtEntityEvent,
    PlayLevelSoundAtPositionEvent, PlaySoundSourceEvent, PlayStreamingSourceEvent, PlayerArmSwingEvent,
    PlayerAttackCooldownResetEvent, PlayerBedEnterEvent, PlayerBreakSpeedEvent, PlayerBucketEntityEvent,
    PlayerCommandEvent, PlayerDestroyItemEvent, PlayerDestroyedBlockEvent, PlayerEditBookEvent,
    PlayerExpCooldownChangeEvent, PlayerFishEvent, PlayerGameModeChangedEvent, PlayerHandshakeEvent,
    PlayerHarvestCheckEvent, PlayerHeartTypeEvent, PlayerInputEvent, PlayerItemCooldownEvent,
    PlayerItemFrameChangeEvent, PlayerLevelChangeEvent, PlayerLoginProfileEvent, PlayerMoveEvent,
    PlayerNameEntityEvent, PlayerNameFormatEvent, PlayerPassageCrossEvent, PlayerPickItemEvent,
    PlayerRecipeDiscoveredEvent, PlayerSetSpawnEvent, PlayerShearEntityEvent, PlayerStartSpectatingEntityEvent,
    PlayerStartTrackingEvent, PlayerStatAwardEvent, PlayerStaysOnGroundSurfaceEvent, PlayerStopSpectatingEntityEvent,
    PlayerStopTrackingEvent, PlayerSwapHandsEvent, PlayerSwitchHotbarSlotPreEvent, PlayerTabListNameFormatEvent,
    PlayerTeleportEndGatewayEvent, PlayerTickPostEvent, PlayerTickPreEvent, PlayerToggleEntityAgeLockEvent,
    PlayerToggleFlightEvent, PlayerTurnEvent, PlayerUnleashEntityEvent, PlayerVelocityEvent,
    PlayerXpChangeEvent, PlayerXpLevelChangeEvent, PortalSpawnEvent, PotentialSpawnsEvent,
    PotionBrewPreEvent, PrepareRenderBuffersEvent, ProjectileImpactEvent, RecipeBookCategoriesEvent,
    RecipePropertySetsEvent, RecipeSourcesEvent, RegisterBlockStateModelsEvent, RegisterBlockTintSourcesEvent,
    RegisterCauldronFluidContentEvent, RegisterCauldronInteractionEvent, RegisterClientCommandsEvent, RegisterClientItemExtensionsEvent,
    RegisterClientTooltipComponentFactoriesEvent, RegisterColorResolversEvent, RegisterCommandsEvent, RegisterDebugEntriesEvent,
    RegisterDebugRenderersEvent, RegisterDimensionTransitionScreenEvent, RegisterEnchantmentEffectsEvent, RegisterEntityLayersEvent,
    RegisterEntityRenderersEvent, RegisterEntitySpectatorShadersEvent, RegisterFluidModelsEvent, RegisterGameTestsEvent,
    RegisterGuiLayersEvent, RegisterItemModelsEvent, RegisterItemTintSourcesEvent, RegisterJsonAnimationTypesEvent,
    RegisterLayerDefinitionsEvent, RegisterModelLoadersEvent, RegisterParticleGroupsEvent, RegisterParticleProvidersEvent,
    RegisterPipelineModifiersEvent, RegisterPresetEditorsEvent, RegisterRangeSelectItemModelPropertyEvent, RegisterRenderControlsEvent,
    RegisterRenderPipelinesEvent, RegisterRenderStateModifiersEvent, RegisterSelectItemModelPropertyEvent, RegisterSpecialModelRendererEvent,
    RegisterSpriteSourcesEvent, RegisterTextureAtlasesEvent, RegisterVillagerProfessionsEvent, ReloadContext,
    RenderArmEvent, RenderFogEvent, RenderFramePostEvent, RenderFramePreEvent,
    RenderGuiPostEvent, RenderGuiPreEvent, RenderHandEvent, RenderItemInFrameEvent,
    RenderLevelStageEvent, RenderLivingPostEvent, RenderLivingPreEvent, RenderNameTagCanRenderEvent,
    RenderNameTagDoRenderEvent, RenderPlayerPostEvent, RenderPlayerPreEvent, RenderTooltipGatherComponentsEvent,
    RenderTooltipPreEvent, RenderTooltipTextureEvent, RenderViewTransformEvent, ResolvePlayerSkinEvent,
    RightClickBlockEvent, RightClickItemEvent, ScreenCharTypedPreEvent, ScreenExclusionAreasEvent,
    ScreenInitPreEvent, ScreenKeyPressedPostEvent, ScreenKeyPressedPreEvent, ScreenKeyReleasedPostEvent,
    ScreenKeyReleasedPreEvent, ScreenMouseButtonPressedPostEvent, ScreenMouseButtonPressedPreEvent, ScreenMouseButtonReleasedPostEvent,
    ScreenMouseButtonReleasedPreEvent, ScreenMouseDraggedPreEvent, ScreenMouseMovedPreEvent, ScreenMouseScrolledPreEvent,
    ScreenPreeditPreEvent, ScreenRenderBackgroundEvent, ScreenRenderForegroundEvent, ScreenRenderInventoryMobEffectsEvent,
    ScreenRenderPostEvent, ScreenRenderPreEvent, ScreenRoomEvent, ScreenTransparentBackgroundEvent,
    ScreenshotEvent, ServerChatEvent, ServerLevelEventEvent, SettingChangedEvent,
    SignChangedEvent, SleepFinishedTimeEvent, SleepSkipNightEvent, SleepStatusAnnounceEvent,
    SleepersNeededEvent, SoundEngineLoadEvent, SpawnerActiveEvent, SpongeAbsorbEvent,
    SpreadPlayersTeleportEvent, StandaloneModelsEvent, SubstituteInlineImagesEvent, SweepAttackEvent,
    TabCompleteEvent, TagsUpdatedEvent, TeleportCommandEvent, TickTargetMillisEvent,
    TickWeatherEffectsEvent, TimeSkipEvent, TntPrimedEvent, ToastAddEvent,
    TradeWithVillagerEvent, UseItemOnBlockEvent, VanillaGameEventEvent, VehicleDamageEvent,
    ViewedLevelSoundEvent, VillageSiegeEvent, WeatherChangeEvent, WindBurstEvent,
    WorldgenHost,
    AddDestroyEffectsEvent, AddHitEffectsEvent, AffectNeighborsAfterRemovalEvent, AnalogOutputEvent,
    AnimateTickEvent, ApplyEffectTickEvent, ApplyEnchantmentsEvent, BeaconColorMultiplierEvent,
    BlockEntityClientTickEvent, BlockEntityDataReceivedEvent, BlockEntityLoadAdditionalEvent, BlockEntityOnLoadEvent,
    BlockEntityPart, BlockEntityRenderBoundingBoxEvent, BlockEntitySaveAdditionalEvent, BlockEntitySubmitEvent,
    BlockEntityTickEvent, BlockEntityViewDistanceEvent, BlockJumpFactorEvent, BlockPart,
    BlockRenderVisibilityEvent, BlockSignalEvent, BlockSpeedFactorEvent, BounceOnEvent,
    BounceRestitutionEvent, BreakProgressPositionsEvent, CanContinueUsingEvent, CanEquipEvent,
    CanFitInsideContainerItemsEvent, CanGrindstoneRepairEvent, CanHarvestBlockEvent, CanPerformActionEvent,
    CanRiderInteractEvent, CanStickToEvent, CollisionShapeEvent, ConnectsToEvent,
    CraftingRemainderEvent, CreatorModIdEvent, DamageItemEvent, EnchantPowerBonusEvent,
    EntityInsideEvent, EntityPart, FallOnEvent, FallingTickEvent,
    FluidPart, FluidRulesEvent, FrictionEvent, GeneralEntityHurtEvent,
    GeneralEntityTickEvent, HasAnalogOutputEvent, InventoryTickEvent, IsBonemealSuccessEvent,
    IsCombineRepairableEvent, IsFertileEvent, IsLadderEvent, IsNotReplaceableByPickActionEvent,
    IsPathfindableEvent, IsPiglinCurrencyEvent, IsPrimaryItemForEvent, IsScaffoldingEvent,
    IsSignalSourceEvent, IsSlimeBlockEvent, IsStickyBlockEvent, ItemAbilityContext,
    ItemAfterVerticalCollisionEvent, ItemDestroyedEvent, ItemNameEvent, ItemPart,
    ItemStackedOnOtherEvent, LevelRandomSide, LevelWriteHost, MakesOpenTrapdoorAboveClimbableEvent,
    MakesPiglinsNeutralEvent, MapColorEvent, MenuButtonEvent, MenuButtonValidEvent,
    MenuClickedEvent, MenuPart, MenuPickAllEvent, MenuQuickMoveEvent,
    MenuSlotRulesEvent, MenuSlotTakeEvent, MenuStillValidEvent, MirrorEvent,
    MobEffectPart, NeighborChangedEvent, OnBlockExplodedEvent, OnBlockPlacedByEvent,
    OnBlockStateChangeEvent, OnCaughtFireEvent, OnChunkUnloadedEvent, OnDestroyedByPushReactionEvent,
    OnDroppedByPlayerEvent, OnEntityItemUpdateEvent, OnEntitySwingEvent, OnLeftClickEntityEvent,
    OnNeighborChangeEvent, OnPlaceEvent, OnShearedEvent, OnStopUsingEvent,
    OnUseTickEvent, PerformBonemealEvent, PlayBreakSoundEvent, PlayHitSoundEvent,
    PreRemoveSideEffectsEvent, RailCanMakeSlopesEvent, RailDirectionEvent, RailFlexibleEvent,
    RailValidShapeEvent, RandomTickEvent, ReleaseUsingEvent, RespawnPositionEvent,
    RotateEvent, ShouldApplyEffectTickThisTickEvent, ShouldCauseBlockBreakResetEvent, ShouldCheckWeakPowerEvent,
    ShouldDisplayFluidOverlayEvent, ShouldHideAdjacentFluidFaceEvent, ShouldRedstoneWireConnectToEvent, SoundTypeEvent,
    SpawnClusterSizeEvent, StateAtViewpointEvent, StatefulBlockEntityEvent, StepOnEvent,
    TickBlockEvent, ToolModifiedStateEvent, TooltipEvent, UseAnimationEvent,
    UseDurationEvent, WeakChangesEvent, XpRepairRatioEvent,
    IngredientEvent, IngredientDefinition, ItemFishedEvent, PlayerCommandsSentEvent, CommandTreeSelection, ScreenOpeningEvent, ScreenOpening, SectionVisibilityEvent, SectionVisibility,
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
pub(crate) const SHARED_STORAGE_CANDIDATES: &[&str] = &[
    "/storage/emulated/0/StarlingPreview",
    "/storage/emulated/0/Starling",
    "/sdcard/StarlingPreview",
    "/sdcard/Starling",
];

/// Primeira pasta de armazenamento compartilhado que existe no aparelho,
/// ou `None` se nenhum candidato for encontrado.
pub(crate) fn shared_storage_dir() -> Option<String> {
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
    if let Some(cp) = std::env::var("DUST_CLASSPATH")
        .into_iter()
        .filter(|s| !s.is_empty())
        .next()
    {
        return cp;
    }
    // 2. SUNRISE_PRIVATE (privado do app no Android).
    if let Some(private) = std::env::var_os("SUNRISE_PRIVATE")
        .into_iter()
        .filter(|s| !s.is_empty())
        .next()
    {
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
    if let Some(dir) = std::env::var("DUST_MODS_DIR")
        .into_iter()
        .filter(|s| !s.is_empty())
        .next()
    {
        return dir;
    }
    // SUNRISE_PRIVATE/dustmods (privado do app no Android).
    if let Some(private) = std::env::var_os("SUNRISE_PRIVATE")
        .into_iter()
        .filter(|s| !s.is_empty())
        .next()
    {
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
        jni::dust_log(&format!("[DustBridge] JVM iniciada; mods Java carregados: {loaded}"));
        for m in jni::loaded_mods() {
            jni::dust_log(&format!("[DustBridge]   mod: {m}"));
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

#[allow(dead_code)]
fn fire_hook_json(name: &str, payload: &str) -> bool {
    let (cont, reply) = jni::dispatch_hook_json(name, payload);
    if let Some(reply) = reply {
        eprintln!("[DustBridge] hook_return({name}): {reply}");
    }
    cont
}

include!("generated/parts_impl_gen.rs");

#[mod_api::sunrise_mod]
impl Hooks for DustBridge {
    fn register(&self, _r: &mut dyn Registrar, _cx: &RegistrationContext) {
        if let Err(err) = ensure_runtime() {
            eprintln!("[DustBridge] Aviso: JVM indisponível na fase register: {err}");
            return;
        }
        let _ = fire_hook_json("register", r#"{"phase":"register"}"#);
        let reg_parts = parts::snapshot();
        if !reg_parts.is_empty() {
            eprintln!("[DustBridge] register: {} part(s) registrados pelo Java", reg_parts.len());
            for p in &reg_parts {
                eprintln!("[DustBridge]   part kind={} id={}", p.kind, p.id);
            }
        }
    }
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
        commands::drain_server(|cmd| generated::commands_gen::dispatch_server(cmd, host));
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
        let (cont, reply) = jni::dispatch_hook_json("server_tick", r#"{"phase":"end"}"#);
        if let Some(reply) = reply {
            eprintln!("[DustBridge] hook_return(server_tick): {reply}");
        }
        if !cont {
            return;
        }
        let reg_parts = parts::snapshot();
        if !reg_parts.is_empty() {
            eprintln!("[DustBridge] parts registered from Java: {}", reg_parts.len());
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
        let _ = fire_hook_json("player_logged_in", "{}");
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
        if !fire_hook_json("player_login", "{}") {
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
        if !fire_hook_json("client_tick_pre", "{}") {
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
        commands::drain_client(|cmd| generated::commands_gen::dispatch_client(cmd, host));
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
        if !fire_hook_json("client_tick_post", "{}") {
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
        if !fire_hook_json("client_stopped", "{}") {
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
        if !fire_hook_json("client_stopping", "{}") {
            return;
        }
        let _ = host;
    }

    fn left_click_empty(&self, host: &mut dyn ClientHost, _event: &mut LeftClickEmptyEvent) {
        if let Err(err) = ensure_runtime() {
            return;
        }
        if !fire_hook_json("left_click_empty", "{}") {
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
        if !fire_hook_json("model_baking_completed", "{}") {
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
        if !fire_hook_json("server_tick_rate_changed", "{}") {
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
        let _ = fire_hook_json("add_attribute_tooltips", "{}");
        let _ = host;
    }

    fn anvil_craft_post(&self, host: &mut dyn ServerHost, _event: &mut AnvilCraftPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("anvil_craft_post", "{}");
        let _ = host;
    }

    fn anvil_damaged(&self, host: &mut dyn ServerHost, _event: &mut AnvilDamagedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("anvil_damaged", "{}");
        let _ = host;
    }

    fn arm_pose_transform(&self, host: &dyn ClientHost, event: &mut ArmPoseTransformEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("arm_pose_transform", "{}");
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
        let _ = fire_hook_json("beacon_state_change", "{}");
        let _ = host;
    }

    fn biome_colors(&self, host: &dyn ClientHost, event: &mut BiomeColorsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("biome_colors", "{}");
        let _ = host;
    }

    fn brewing_fuel(&self, host: &mut dyn ServerHost, _event: &mut BrewingFuelEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("brewing_fuel", "{}");
        let _ = host;
    }

    fn brewing_start(&self, host: &mut dyn ServerHost, _event: &mut BrewingStartEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("brewing_start", "{}");
        let _ = host;
    }

    fn calculate_player_turn(&self, host: &dyn ClientHost, event: &mut CalculatePlayerTurnEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("calculate_player_turn", "{}");
        let _ = host;
    }

    fn camera_distance(&self, host: &dyn ClientHost, event: &mut CameraDistanceEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("camera_distance", "{}");
        let _ = host;
    }

    fn camera_position(&self, host: &dyn ClientHost, event: &mut CameraPositionEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("camera_position", "{}");
        let _ = host;
    }

    fn camera_submersion(&self, host: &dyn ClientHost, event: &mut CameraSubmersionEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("camera_submersion", "{}");
        let _ = host;
    }

    fn camera_type_cycle(&self, host: &mut dyn ClientHost, _event: &mut CameraTypeCycleEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("camera_type_cycle", "{}");
        let _ = host;
    }

    fn campfire_start(&self, host: &mut dyn ServerHost, _event: &mut CampfireStartEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("campfire_start", "{}");
        let _ = host;
    }

    fn can_player_sleep(&self, host: &mut dyn ServerHost, _event: &mut CanPlayerSleepEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("can_player_sleep", "{}");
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
        let _ = fire_hook_json("chat_suggestion_applied", "{}");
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
        let _ = fire_hook_json("client_break_progress", "{}");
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
        let _ = fire_hook_json("client_information_updated", "{}");
        let _ = host;
    }

    fn client_packet(&self, host: &mut dyn ClientHost, _event: &mut ClientPacketEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("client_packet", "{}");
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
        let _ = fire_hook_json("client_pause_change_post", "{}");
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
        let _ = fire_hook_json("client_player_change_game_type", "{}");
        let _ = host;
    }

    fn client_player_clone(&self, host: &mut dyn ClientHost, event: &mut ClientPlayerCloneEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("client_player_clone", "{}");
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
        let _ = fire_hook_json("client_player_logging_in", "{}");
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
        let _ = fire_hook_json("client_player_logging_out", "{}");
        let _ = host;
    }

    fn compost_item(&self, host: &mut dyn ServerHost, _event: &mut CompostItemEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("compost_item", "{}");
        let _ = host;
    }

    fn compute_camera_angles(&self, host: &dyn ClientHost, event: &mut ComputeCameraAnglesEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("compute_camera_angles", "{}");
        let _ = host;
    }

    fn compute_fog_color(&self, host: &dyn ClientHost, event: &mut ComputeFogColorEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("compute_fog_color", "{}");
        let _ = host;
    }

    fn compute_fov(&self, host: &dyn ClientHost, event: &mut ComputeFovEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("compute_fov", "{}");
        let _ = host;
    }

    fn compute_fov_modifier(&self, host: &dyn ClientHost, event: &mut ComputeFovModifierEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("compute_fov_modifier", "{}");
        let _ = host;
    }

    fn console_line(&self, host: &mut dyn ServerHost, _event: &mut ConsoleLineEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("console_line", "{}");
        let _ = host;
    }

    fn consume_effect(&self, host: &mut dyn ServerHost, _event: &mut ConsumeEffectEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("consume_effect", "{}");
        let _ = host;
    }

    fn crafter_craft(&self, host: &mut dyn ServerHost, _event: &mut CrafterCraftEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("crafter_craft", "{}");
        let _ = host;
    }

    fn creeper_ignite(&self, host: &mut dyn ServerHost, _event: &mut CreeperIgniteEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("creeper_ignite", "{}");
        let _ = host;
    }

    fn creeper_power(&self, host: &mut dyn ServerHost, event: &mut CreeperPowerEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("creeper_power", "{}");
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
        let _ = fire_hook_json("customize_chat_overlay", "{}");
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
        let _ = fire_hook_json("difficulty_changed", "{}");
        let _ = host;
    }

    fn dragon_respawn_stage(&self, host: &mut dyn ServerHost, event: &mut DragonRespawnStageEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("dragon_respawn_stage", "{}");
        let _ = host;
    }

    fn enchant_item(&self, host: &mut dyn ServerHost, _event: &mut EnchantItemEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("enchant_item", "{}");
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
        let _ = fire_hook_json("end_crystal_destroyed", "{}");
        let _ = host;
    }

    fn entities_load(&self, host: &mut dyn ServerHost, _event: &mut EntitiesLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entities_load", "{}");
        let _ = host;
    }

    fn entities_unload(&self, host: &mut dyn ServerHost, _event: &mut EntitiesUnloadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entities_unload", "{}");
        let _ = host;
    }

    fn exp_bottle(&self, host: &mut dyn ServerHost, event: &mut ExpBottleEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("exp_bottle", "{}");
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
        let _ = fire_hook_json("experience_orb_can_merge", "{}");
        let _ = host;
    }

    fn explosion_prime(&self, host: &mut dyn ServerHost, event: &mut ExplosionPrimeEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("explosion_prime", "{}");
        let _ = host;
    }

    fn firework_explode(&self, host: &mut dyn ServerHost, event: &mut FireworkExplodeEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("firework_explode", "{}");
        let _ = host;
    }

    fn fluid_tooltip(&self, host: &dyn ClientHost, event: &mut FluidTooltipEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("fluid_tooltip", "{}");
        let _ = host;
    }

    fn furnace_burn(&self, host: &mut dyn ServerHost, _event: &mut FurnaceBurnEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("furnace_burn", "{}");
        let _ = host;
    }

    fn furnace_smelt(&self, host: &mut dyn ServerHost, _event: &mut FurnaceSmeltEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("furnace_smelt", "{}");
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
        let _ = fire_hook_json("furnace_start_smelt", "{}");
        let _ = host;
    }

    fn game_rule_changed(&self, host: &mut dyn ServerHost, _event: &mut GameRuleChangedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("game_rule_changed", "{}");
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
        let _ = fire_hook_json("gather_effect_screen_tooltips", "{}");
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
        let _ = fire_hook_json("gather_skipped_attribute_tooltips", "{}");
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
        let _ = fire_hook_json("get_equipment_drop_chance", "{}");
        let _ = host;
    }

    fn gui_layer_post(&self, host: &dyn ClientHost, event: &mut GuiLayerPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("gui_layer_post", "{}");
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
        let _ = fire_hook_json("hopper_inventory_search", "{}");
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
        let _ = fire_hook_json("hotbar_attack_indicator_progress", "{}");
        let _ = host;
    }

    fn humanoid_setup_anim(&self, host: &dyn ClientHost, event: &mut HumanoidSetupAnimEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("humanoid_setup_anim", "{}");
        let _ = host;
    }

    fn input_key(&self, host: &mut dyn ClientHost, _event: &mut InputKeyEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("input_key", "{}");
        let _ = host;
    }

    fn item_crafted(&self, host: &mut dyn ServerHost, _event: &mut ItemCraftedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("item_crafted", "{}");
        let _ = host;
    }

    fn item_expire(&self, host: &mut dyn ServerHost, event: &mut ItemExpireEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("item_expire", "{}");
        let _ = host;
    }

    fn item_model_property(&self, host: &dyn ClientHost, event: &mut ItemModelPropertyEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("item_model_property", "{}");
        let _ = host;
    }

    fn item_picked_up(&self, host: &mut dyn ServerHost, _event: &mut ItemPickedUpEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("item_picked_up", "{}");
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
        let _ = fire_hook_json("item_picked_up_post", "{}");
        let _ = host;
    }

    fn item_spawn(&self, host: &mut dyn ServerHost, _event: &mut ItemSpawnEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("item_spawn", "{}");
        let _ = host;
    }

    fn item_tooltip(&self, host: &dyn ClientHost, event: &mut ItemTooltipEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("item_tooltip", "{}");
        let _ = host;
    }

    fn living_breathe(&self, host: &mut dyn ServerHost, event: &mut LivingBreatheEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_breathe", "{}");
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
        let _ = fire_hook_json("living_conversion_post", "{}");
        let _ = host;
    }

    fn living_death_post(&self, host: &mut dyn ServerHost, _event: &mut LivingDeathPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_death_post", "{}");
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
        let _ = fire_hook_json("living_equipment_change", "{}");
        let _ = host;
    }

    fn menu_background(&self, host: &dyn ClientHost, event: &mut MenuBackgroundEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("menu_background", "{}");
        let _ = host;
    }

    fn mob_effect_added(&self, host: &mut dyn ServerHost, _event: &mut MobEffectAddedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("mob_effect_added", "{}");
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
        let _ = fire_hook_json("mod_container_viewers", "{}");
        let _ = host;
    }

    fn mouse_button_post(&self, host: &mut dyn ClientHost, event: &mut MouseButtonPostEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("mouse_button_post", "{}");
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
        let _ = fire_hook_json("movement_input_update", "{}");
        let _ = host;
    }

    fn music(&self, host: &dyn ClientHost, event: &mut MusicEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("music", "{}");
        let _ = host;
    }

    fn panel_event(&self, host: &mut dyn ClientHost, _event: &mut PanelEventEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("panel_event", "{}");
        let _ = host;
    }

    fn play_sound(&self, host: &mut dyn ClientHost, _event: &mut PlaySoundEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("play_sound", "{}");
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
        let _ = fire_hook_json("player_advancement_done", "{}");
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
        let _ = fire_hook_json("player_advancement_progress", "{}");
        let _ = host;
    }

    fn player_bed_leave(&self, host: &mut dyn ServerHost, _event: &mut PlayerBedLeaveEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_bed_leave", "{}");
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
        let _ = fire_hook_json("player_brewed_potion", "{}");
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
        let _ = fire_hook_json("player_bundle_item_select", "{}");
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
        let _ = fire_hook_json("player_change_beacon_effect", "{}");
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
        let _ = fire_hook_json("player_changed_dimension", "{}");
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
        let _ = fire_hook_json("player_client_loaded_world", "{}");
        let _ = host;
    }

    fn player_clone(&self, host: &mut dyn ServerHost, _event: &mut PlayerCloneEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_clone", "{}");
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
        let _ = fire_hook_json("player_container_close", "{}");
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
        let _ = fire_hook_json("player_container_open", "{}");
        let _ = host;
    }

    fn player_deep_sleep(&self, host: &mut dyn ServerHost, _event: &mut PlayerDeepSleepEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_deep_sleep", "{}");
        let _ = host;
    }

    fn player_egg_throw(&self, host: &mut dyn ServerHost, _event: &mut PlayerEggThrowEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_egg_throw", "{}");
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
        let _ = fire_hook_json("player_elytra_boost", "{}");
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
        let _ = fire_hook_json("player_enchant_item", "{}");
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
        let _ = fire_hook_json("player_flower_pot_manipulate", "{}");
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
        let _ = fire_hook_json("player_flyable_fall", "{}");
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
        let _ = fire_hook_json("player_insert_lectern_book", "{}");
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
        let _ = fire_hook_json("player_inventory_changed", "{}");
        let _ = host;
    }

    fn player_item_mend(&self, host: &mut dyn ServerHost, _event: &mut PlayerItemMendEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_item_mend", "{}");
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
        let _ = fire_hook_json("player_item_smithed", "{}");
        let _ = host;
    }

    fn player_kicked(&self, host: &mut dyn ServerHost, _event: &mut PlayerKickedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_kicked", "{}");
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
        let _ = fire_hook_json("player_lectern_page_change", "{}");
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
        let _ = fire_hook_json("player_load_from_file", "{}");
        let _ = host;
    }

    fn player_logged_out(&self, host: &mut dyn ServerHost, _event: &mut PlayerLoggedOutEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_logged_out", "{}");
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
        let _ = fire_hook_json("player_loom_pattern_select", "{}");
        let _ = host;
    }

    fn player_map_filled(&self, host: &mut dyn ServerHost, _event: &mut PlayerMapFilledEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_map_filled", "{}");
        let _ = host;
    }

    fn player_open_sign(&self, host: &mut dyn ServerHost, _event: &mut PlayerOpenSignEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_open_sign", "{}");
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
        let _ = fire_hook_json("player_pickup_arrow", "{}");
        let _ = host;
    }

    fn player_pong(&self, host: &mut dyn ServerHost, _event: &mut PlayerPongEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_pong", "{}");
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
        let _ = fire_hook_json("player_recipe_book_click", "{}");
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
        let _ = fire_hook_json("player_recipe_book_settings_change", "{}");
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
        let _ = fire_hook_json("player_respawn_position", "{}");
        let _ = host;
    }

    fn player_respawned(&self, host: &mut dyn ServerHost, _event: &mut PlayerRespawnedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_respawned", "{}");
        let _ = host;
    }

    fn player_riptide(&self, host: &mut dyn ServerHost, _event: &mut PlayerRiptideEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_riptide", "{}");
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
        let _ = fire_hook_json("player_save_to_file", "{}");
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
        let _ = fire_hook_json("player_shield_disable", "{}");
        let _ = host;
    }

    fn player_sprint(&self, host: &mut dyn ServerHost, _event: &mut PlayerSprintEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_sprint", "{}");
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
        let _ = fire_hook_json("player_stonecutter_recipe_select", "{}");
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
        let _ = fire_hook_json("player_swap_with_equipment_slot", "{}");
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
        let _ = fire_hook_json("player_switch_hotbar_slot_post", "{}");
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
        let _ = fire_hook_json("player_take_lectern_book", "{}");
        let _ = host;
    }

    fn player_teleported(&self, host: &mut dyn ServerHost, _event: &mut PlayerTeleportedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_teleported", "{}");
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
        let _ = fire_hook_json("player_toggle_sneak", "{}");
        let _ = host;
    }

    fn portal_create(&self, host: &mut dyn ServerHost, _event: &mut PortalCreateEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("portal_create", "{}");
        let _ = host;
    }

    fn potion_brew_post(&self, host: &mut dyn ServerHost, event: &mut PotionBrewPostEvent<'_, '_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("potion_brew_post", "{}");
        let _ = host;
    }

    fn potion_splash(&self, host: &mut dyn ServerHost, _event: &mut PotionSplashEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("potion_splash", "{}");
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
        let _ = fire_hook_json("prepare_hopper_transfer", "{}");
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
        let _ = fire_hook_json("prepare_item_enchant", "{}");
        let _ = host;
    }

    fn raid_spawn_wave(&self, host: &mut dyn ServerHost, event: &mut RaidSpawnWaveEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("raid_spawn_wave", "{}");
        let _ = host;
    }

    fn raid_state_change(&self, host: &mut dyn ServerHost, _event: &mut RaidStateChangeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("raid_state_change", "{}");
        let _ = host;
    }

    fn recipes_received(&self, host: &mut dyn ClientHost, _event: &mut RecipesReceivedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("recipes_received", "{}");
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
        let _ = fire_hook_json("register_configuration_tasks", "{}");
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
        let _ = fire_hook_json("resource_pack_status", "{}");
        let _ = host;
    }

    fn right_click_empty(&self, host: &mut dyn ClientHost, event: &mut RightClickEmptyEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("right_click_empty", "{}");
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
        let _ = fire_hook_json("screen_char_typed_post", "{}");
        let _ = host;
    }

    fn screen_closing(&self, host: &dyn ClientHost, event: &mut ScreenClosingEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("screen_closing", "{}");
        let _ = host;
    }

    fn screen_files_dropped(&self, host: &dyn ClientHost, event: &mut ScreenFilesDroppedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("screen_files_dropped", "{}");
        let _ = host;
    }

    fn screen_init_post(&self, host: &dyn ClientHost, event: &mut ScreenInitPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("screen_init_post", "{}");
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
        let _ = fire_hook_json("screen_mouse_dragged_post", "{}");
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
        let _ = fire_hook_json("screen_mouse_scrolled_post", "{}");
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
        let _ = fire_hook_json("screen_pointer_motion", "{}");
        let _ = host;
    }

    fn screen_preedit_post(&self, host: &dyn ClientHost, event: &mut ScreenPreeditPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("screen_preedit_post", "{}");
        let _ = host;
    }

    fn sculk_bloom(&self, host: &mut dyn ServerHost, _event: &mut SculkBloomEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("sculk_bloom", "{}");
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
        let _ = fire_hook_json("server_about_to_start", "{}");
        let _ = host;
    }

    fn server_started(&self, host: &mut dyn ServerHost, event: &mut ServerStartedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("server_started", "{}");
        let _ = host;
    }

    fn server_starting(&self, host: &mut dyn ServerHost, event: &mut ServerStartingEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("server_starting", "{}");
        let _ = host;
    }

    fn server_stopped(&self, host: &mut dyn ServerHost, event: &mut ServerStoppedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("server_stopped", "{}");
        let _ = host;
    }

    fn server_stopping(&self, host: &mut dyn ServerHost, event: &mut ServerStoppingEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("server_stopping", "{}");
        let _ = host;
    }

    fn shader_params(&self, host: &dyn ClientHost, event: &mut ShaderParamsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("shader_params", "{}");
        let _ = host;
    }

    fn spawn_change(&self, host: &mut dyn ServerHost, _event: &mut SpawnChangeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("spawn_change", "{}");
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
        let _ = fire_hook_json("submit_custom_geometry", "{}");
        let _ = host;
    }

    fn target_hit(&self, host: &mut dyn ServerHost, _event: &mut TargetHitEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("target_hit", "{}");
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
        let _ = fire_hook_json("texture_atlas_stitched", "{}");
        let _ = host;
    }

    fn trade_select(&self, host: &mut dyn ServerHost, _event: &mut TradeSelectEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("trade_select", "{}");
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
        let _ = fire_hook_json("vault_change_state", "{}");
        let _ = host;
    }

    fn vault_loot(&self, host: &mut dyn ServerHost, _event: &mut VaultLootEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("vault_loot", "{}");
        let _ = host;
    }

    fn vehicle_create(&self, host: &mut dyn ServerHost, _event: &mut VehicleCreateEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("vehicle_create", "{}");
        let _ = host;
    }

    fn vehicle_destroy(&self, host: &mut dyn ServerHost, _event: &mut VehicleDestroyEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("vehicle_destroy", "{}");
        let _ = host;
    }

    fn vehicle_moved(&self, host: &mut dyn ServerHost, _event: &mut VehicleMovedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("vehicle_moved", "{}");
        let _ = host;
    }

    fn visuals(&self, host: &dyn ClientHost, event: &mut VisualsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("visuals", "{}");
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
        let _ = fire_hook_json("whitelist_state_update", "{}");
        let _ = host;
    }

    fn window_resize(&self, host: &mut dyn ClientHost, event: &mut WindowResizeEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("window_resize", "{}");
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
        let _ = fire_hook_json("world_border_bounds_change_finish", "{}");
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
        let _ = fire_hook_json("world_border_bounds_changed", "{}");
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
        let _ = fire_hook_json("world_border_center_changed", "{}");
        let _ = host;
    }

    fn world_save_start(&self, host: &mut dyn ServerHost, event: &mut WorldSaveStartEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("world_save_start", "{}");
        let _ = host;
    }

    fn world_saved(&self, host: &mut dyn ServerHost, event: &mut WorldSavedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("world_saved", "{}");
        let _ = host;
    }

    fn xp_orb_targeting(&self, host: &mut dyn ServerHost, _event: &mut XpOrbTargetingEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("xp_orb_targeting", "{}");
        let _ = host;
    }

    fn animal_tame(&self, _host: &mut dyn ServerHost, _event: &mut AnimalTameEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("animal_tame", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn anvil_craft_pre(&self, _host: &mut dyn ServerHost, _event: &mut AnvilCraftPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("anvil_craft_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn attack_entity(&self, _host: &mut dyn ServerHost, _event: &mut AttackEntityEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("attack_entity", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn baby_entity_spawn(&self, _host: &mut dyn ServerHost, _event: &mut BabyEntitySpawnEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("baby_entity_spawn", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn bell_ring(&self, _level: &dyn LevelHost, _event: &mut BellRingEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("bell_ring", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_burn(&self, _level: &dyn LevelHost, _event: &mut BlockBurnEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("block_burn", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_drops(&self, _level: &dyn LevelHost, _event: &mut BlockDropsEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("block_drops", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    // --- Phase 1: 387 validated Hooks methods (listen / collect / cancel) ---

    fn add_client_reload_listeners(&self, _context: &dyn ClientReloadListenerContext, _event: &mut AddClientReloadListenersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("add_client_reload_listeners", "{}");
    }

    fn add_pack_finders(&self, _context: &mut dyn PackDiscoveryContext, _event: &mut AddPackFindersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("add_pack_finders", "{}");
    }

    fn add_section_geometry(&self, _context: &RegistrationContext, _event: &mut AddSectionGeometryEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("add_section_geometry", "{}");
    }

    fn add_server_reload_listeners(&self, _context: &dyn ReloadContext, _event: &mut AddServerReloadListenersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("add_server_reload_listeners", "{}");
    }

    fn alter_ground(&self, _context: &dyn WorldgenHost, _event: &mut AlterGroundEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("alter_ground", "{}");
    }

    fn anvil_update(&self, _host: HostSide, _event: &mut AnvilUpdateEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("anvil_update", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn armor_hurt(&self, _host: &mut dyn ServerHost, _event: &mut ArmorHurtEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("armor_hurt", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn armor_stand_manipulate(&self, _host: &mut dyn ServerHost, _event: &mut ArmorStandManipulateEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("armor_stand_manipulate", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn arrow_loose(&self, _host: &mut dyn ServerHost, _event: &mut ArrowLooseEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("arrow_loose", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn arrow_nock(&self, _host: &mut dyn ServerHost, _event: &mut ArrowNockEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("arrow_nock", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_break_progress_update(&self, _host: &mut dyn ServerHost, _event: &mut BlockBreakProgressUpdateEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("block_break_progress_update", "{}");
    }

    fn block_changed(&self, _level: &dyn LevelHost, _event: &mut BlockChangedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("block_changed", "{}");
    }

    fn block_cook(&self, _host: &mut dyn ServerHost, _event: &mut BlockCookEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("block_cook", "{}");
    }

    fn block_damage_abort(&self, _host: &mut dyn ServerHost, _event: &mut BlockDamageAbortEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("block_damage_abort", "{}");
    }

    fn block_dispense_armor(&self, _host: &mut dyn ServerHost, _event: &mut BlockDispenseArmorEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("block_dispense_armor", "{}");
    }

    fn block_entity_type_add_blocks(&self, _context: &RegistrationContext, _event: &mut BlockEntityTypeAddBlocksEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("block_entity_type_add_blocks", "{}");
    }

    fn block_fade(&self, _level: &dyn LevelHost, _event: &mut BlockFadeEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("block_fade", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_failed_dispense(&self, _host: &mut dyn ServerHost, _event: &mut BlockFailedDispenseEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("block_failed_dispense", "{}");
    }

    fn block_form(&self, _level: &dyn LevelHost, _event: &mut BlockFormEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("block_form", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_grow_feature(&self, _level: &mut dyn LevelRandomHost, _event: &mut BlockGrowFeatureEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("block_grow_feature", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_highlight(&self, _host: &dyn ClientHost, _event: &mut BlockHighlightEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("block_highlight", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_ignite(&self, _level: &dyn LevelHost, _event: &mut BlockIgniteEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("block_ignite", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_interaction_range(&self, _context: &dyn LoopContext, _event: &mut BlockInteractionRangeEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("block_interaction_range", "{}");
    }

    fn block_lock_check(&self, _host: &mut dyn ServerHost, _event: &mut BlockLockCheckEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("block_lock_check", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_receive_game(&self, _host: &mut dyn ServerHost, _event_: &mut BlockReceiveGameEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("block_receive_game", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_shear_entity(&self, _host: &mut dyn ServerHost, _event: &mut BlockShearEntityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("block_shear_entity", "{}");
    }

    fn block_spread(&self, _level: &dyn LevelHost, _event: &mut BlockSpreadEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("block_spread", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_tool_modification(&self, _host: &dyn Host, _event: &mut BlockToolModificationEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("block_tool_modification", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn blocks(&self, _context: &RegistrationContext, _event: &mut BlocksEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("blocks", "{}");
    }

    fn bonemeal(&self, _host: HostSide, _event: &mut BonemealEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("bonemeal", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn break_block(&self, _host: &mut dyn ServerHost, _event: &mut BreakBlockEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("break_block", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn broadcast_message(&self, _host: &dyn Host, _event: &mut BroadcastMessageEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("broadcast_message", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn bucket_empty(&self, _host: &mut dyn ServerHost, _event: &mut BucketEmptyEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("bucket_empty", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn build_creative_mode_tab_contents(&self, _host: HostSide, _event: &mut BuildCreativeModeTabContentsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("build_creative_mode_tab_contents", "{}");
    }

    fn cauldron_level_changed(&self, _level: &dyn LevelHost, _event: &mut CauldronLevelChangedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("cauldron_level_changed", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn chat_recipient(&self, _host: &mut dyn ServerHost, _event: &mut ChatRecipientEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("chat_recipient", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn chunk_data_load(&self, _context: &dyn ChunkDiskHost, _event: &mut ChunkDataLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("chunk_data_load", "{}");
    }

    fn chunk_data_save(&self, _context: &dyn ChunkDiskHost, _event: &mut ChunkDataSaveEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("chunk_data_save", "{}");
    }

    fn chunk_load(&self, _host: &mut dyn ServerHost, _event: &mut ChunkLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("chunk_load", "{}");
    }

    fn chunk_sent(&self, _host: &mut dyn ServerHost, _event: &mut ChunkSentEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("chunk_sent", "{}");
    }

    fn chunk_ticket_level_updated(&self, _host: &mut dyn ServerHost, _event: &mut ChunkTicketLevelUpdatedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("chunk_ticket_level_updated", "{}");
    }

    fn chunk_unload(&self, _host: &mut dyn ServerHost, _event: &mut ChunkUnloadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("chunk_unload", "{}");
    }

    fn chunk_unwatch(&self, _host: &mut dyn ServerHost, _event: &mut ChunkUnwatchEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("chunk_unwatch", "{}");
    }

    fn chunk_watch(&self, _host: &mut dyn ServerHost, _event: &mut ChunkWatchEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("chunk_watch", "{}");
    }

    fn client_attack_target(&self, _host: &mut dyn ClientHost, _event: &mut ClientAttackTargetEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("client_attack_target", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_block_changed(&self, _host: &dyn ClientHost, _event: &mut ClientBlockChangedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("client_block_changed", "{}");
    }

    fn client_chat(&self, _host: &mut dyn ClientHost, _event: &mut ClientChatEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("client_chat", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_chat_received(&self, _host: &mut dyn ClientHost, _event: &mut ClientChatReceivedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("client_chat_received", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_chunk_load(&self, _host: &mut dyn ClientHost, _event: &mut ClientChunkLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("client_chunk_load", "{}");
    }

    fn client_chunk_unload(&self, _host: &mut dyn ClientHost, _event: &mut ClientChunkUnloadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("client_chunk_unload", "{}");
    }

    fn client_level_load(&self, _host: &mut dyn ClientHost, _event: &mut ClientLevelLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("client_level_load", "{}");
    }

    fn client_level_unload(&self, _host: &mut dyn ClientHost, _event: &mut ClientLevelUnloadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("client_level_unload", "{}");
    }

    fn client_mining_predict(&self, _host: &dyn ClientHost, _event: &mut ClientMiningPredictEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("client_mining_predict", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_packet_send(&self, _host: &dyn ClientHost, _event: &mut ClientPacketSendEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("client_packet_send", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_particle_add(&self, _event: &mut ClientParticleAddEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("client_particle_add", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_pause_change_pre(&self, _host: &mut dyn ClientHost, _event: &mut ClientPauseChangePreEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("client_pause_change_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_pick(&self, _host: &mut dyn ClientHost, _event: &mut ClientPickEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("client_pick", "{}");
    }

    fn client_resources_reloaded(&self, _context: &dyn ClientReloadHost, _event: &mut ClientResourcesReloadedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("client_resources_reloaded", "{}");
    }

    fn client_setup(&self, _context: &mut dyn ClientSetupContext, _event: &mut ClientSetupEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("client_setup", "{}");
    }

    fn client_take_item_entity(&self, _host: &dyn ClientHost, _event: &mut ClientTakeItemEntityEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("client_take_item_entity", "{}");
    }

    fn component_hover(&self, _host: &dyn ClientHost, _event: &mut ComponentHoverEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("component_hover", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn component_types(&self, _context: &RegistrationContext, _event: &mut ComponentTypesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("component_types", "{}");
    }

    fn container_loot_filled(&self, _level: &dyn LevelHost, _event: &mut ContainerLootFilledEvent<'_, '_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("container_loot_filled", "{}");
    }

    fn container_opened(&self, _host: &mut dyn ServerHost, _event: &mut ContainerOpenedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("container_opened", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn create_fluid_source(&self, _level: &dyn LevelHost, _event: &mut CreateFluidSourceEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("create_fluid_source", "{}");
    }

    fn create_skull_models(&self, _context: &RegistrationContext, _event: &mut CreateSkullModelsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("create_skull_models", "{}");
    }

    fn create_spawn_position(&self, _host: &mut dyn ServerHost, _event: &mut CreateSpawnPositionEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("create_spawn_position", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn creative_slot(&self, _host: &mut dyn ServerHost, _event: &mut CreativeSlotEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("creative_slot", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn critical_hit(&self, _host: HostSide, _event: &mut CriticalHitEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("critical_hit", "{}");
    }

    fn crop_grow_post(&self, _level: &mut dyn LevelRandomHost, _event: &mut CropGrowPostEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("crop_grow_post", "{}");
    }

    fn crop_grow_pre(&self, _level: &mut dyn LevelRandomHost, _event: &mut CropGrowPreEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("crop_grow_pre", "{}");
    }

    fn custom_click_action(&self, _host: &mut dyn ServerHost, _event: &mut CustomClickActionEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("custom_click_action", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn customize_boss_event_progress(&self, _host: &dyn ClientHost, _event: &mut CustomizeBossEventProgressEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("customize_boss_event_progress", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn data_maps_updated(&self, _context: &dyn ReloadContext, _event: &mut DataMapsUpdatedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("data_maps_updated", "{}");
    }

    fn data_pack_files(&self, _host: &mut dyn ServerHost, _event: &mut DataPackFilesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("data_pack_files", "{}");
    }

    fn datapack_sync(&self, _host: &mut dyn ServerHost, _event: &mut DatapackSyncEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("datapack_sync", "{}");
    }

    fn default_components_bound(&self, _context: &dyn ReloadContext, _event: &mut DefaultComponentsBoundEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("default_components_bound", "{}");
    }

    fn dragon_fight_tick(&self, _host: &mut dyn ServerHost, _event: &mut DragonFightTickEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("dragon_fight_tick", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn effect_particle_modification(&self, _host: &dyn Host, _event: &mut EffectParticleModificationEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("effect_particle_modification", "{}");
    }

    fn emissive(&self, _context: &RegistrationContext, _event: &mut EmissiveEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("emissive", "{}");
    }

    fn enchanted_block_loot(&self, _level_: &dyn LevelHost, _event: &mut EnchantedBlockLootEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("enchanted_block_loot", "{}");
    }

    fn enchanted_entity_loot(&self, _host: &mut dyn ServerHost, _event: &mut EnchantedEntityLootEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("enchanted_entity_loot", "{}");
    }

    fn enchantment_level_set(&self, _host: &mut dyn ServerHost, _event: &mut EnchantmentLevelSetEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("enchantment_level_set", "{}");
    }

    fn ender_entity_teleport(&self, _context: &dyn LoopContext, _event: &mut EnderEntityTeleportEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("ender_entity_teleport", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn ender_pearl_teleport(&self, _host: &mut dyn ServerHost, _event: &mut EnderPearlTeleportEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("ender_pearl_teleport", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn enderman_anger(&self, _host: &dyn Host, _event: &mut EndermanAngerEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("enderman_anger", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_break_door(&self, _host: &mut dyn ServerHost, _event: &mut EntityBreakDoorEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_break_door", "{}");
    }

    fn entity_breed(&self, _host: &mut dyn ServerHost, _event: &mut EntityBreedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_breed", "{}");
    }

    fn entity_change_block(&self, _host: &mut dyn ServerHost, _event: &mut EntityChangeBlockEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_change_block", "{}");
    }

    fn entity_change_block_pre(&self, _host: &mut dyn ServerHost, _event: &mut EntityChangeBlockPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("entity_change_block_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_constructing(&self, _host: HostSide, _event: &mut EntityConstructingEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_constructing", "{}");
    }

    fn entity_drop_item(&self, _host: &mut dyn ServerHost, _event: &mut EntityDropItemEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_drop_item", "{}");
    }

    fn entity_enter_block(&self, _host: &mut dyn ServerHost, _event: &mut EntityEnterBlockEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_enter_block", "{}");
    }

    fn entity_enter_love_mode(&self, _host: &mut dyn ServerHost, _event: &mut EntityEnterLoveModeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_enter_love_mode", "{}");
    }

    fn entity_entering_section(&self, _host: HostSide, _event: &mut EntityEnteringSectionEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_entering_section", "{}");
    }

    fn entity_interact_specific(&self, _host: &mut dyn ServerHost, _event: &mut EntityInteractSpecificEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("entity_interact_specific", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_invulnerability_check(&self, _level: LevelSide, _event: &mut EntityInvulnerabilityCheckEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_invulnerability_check", "{}");
    }

    fn entity_join_level(&self, _host: &mut dyn ServerHost, _event: &mut EntityJoinLevelEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("entity_join_level", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_leave_level(&self, _host: HostSide, _event: &mut EntityLeaveLevelEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_leave_level", "{}");
    }

    fn entity_mob_griefing(&self, _host: &dyn Host, _event: &mut EntityMobGriefingEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_mob_griefing", "{}");
    }

    fn entity_mount(&self, _host: &mut dyn ServerHost, _event: &mut EntityMountEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("entity_mount", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_move(&self, _context: &dyn LoopContext, _event: &mut EntityMoveEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("entity_move", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_outline(&self, _host: &dyn ClientHost, _event: &mut EntityOutlineEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_outline", "{}");
    }

    fn entity_place(&self, _host: &mut dyn ServerHost, _event: &mut EntityPlaceEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("entity_place", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_portal(&self, _host: &mut dyn ServerHost, _event: &mut EntityPortalEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_portal", "{}");
    }

    fn entity_pose_change(&self, _host: &mut dyn ServerHost, _event: &mut EntityPoseChangeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_pose_change", "{}");
    }

    fn entity_size(&self, _host: &dyn Host, _event: &mut EntitySizeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_size", "{}");
    }

    fn entity_struck_by_lightning(&self, _host: &mut dyn ServerHost, _event: &mut EntityStruckByLightningEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("entity_struck_by_lightning", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_tame(&self, _host: &mut dyn ServerHost, _event: &mut EntityTameEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_tame", "{}");
    }

    fn entity_teleport(&self, _host: &mut dyn ServerHost, _event: &mut EntityTeleportEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_teleport", "{}");
    }

    fn entity_tick_post(&self, _host: HostSide, _event: &mut EntityTickPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_tick_post", "{}");
    }

    fn entity_tick_pre(&self, _host: HostSide, _event: &mut EntityTickPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("entity_tick_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_toggle_glide(&self, _host: &mut dyn ServerHost, _event: &mut EntityToggleGlideEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_toggle_glide", "{}");
    }

    fn entity_travel_to_dimension(&self, _host: &mut dyn ServerHost, _event: &mut EntityTravelToDimensionEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("entity_travel_to_dimension", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_unleash(&self, _host: &mut dyn ServerHost, _event: &mut EntityUnleashEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("entity_unleash", "{}");
    }

    fn experience_orb_merge(&self, _host: &mut dyn ServerHost, _event: &mut ExperienceOrbMergeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("experience_orb_merge", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn explosion_detonate(&self, _host: &mut dyn ServerHost, _event: &mut ExplosionDetonateEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("explosion_detonate", "{}");
    }

    fn explosion_knockback(&self, _host: &mut dyn ServerHost, _event: &mut ExplosionKnockbackEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("explosion_knockback", "{}");
    }

    fn explosion_start(&self, _host: &mut dyn ServerHost, _event: &mut ExplosionStartEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("explosion_start", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn extend_poi_types(&self, _context: &RegistrationContext, _event: &mut ExtendPoiTypesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("extend_poi_types", "{}");
    }

    fn extract_block_screen_effect(&self, _host: &dyn ClientHost, _event: &mut ExtractBlockScreenEffectEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("extract_block_screen_effect", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn farmland_trample(&self, _host: &mut dyn ServerHost, _event: &mut FarmlandTrampleEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("farmland_trample", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn fill_bucket(&self, _host: &mut dyn ServerHost, _event: &mut FillBucketEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("fill_bucket", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn finalize_spawn(&self, _host: &dyn Host, _event: &mut FinalizeSpawnEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("finalize_spawn", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn flip_frame(&self, _host: &mut dyn ClientHost, _event: &mut FlipFrameEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("flip_frame", "{}");
    }

    fn fluid_flow(&self, _context: &dyn LoopContext, _event: &mut FluidFlowEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("fluid_flow", "{}");
    }

    fn fluid_level_change(&self, _level: &dyn LevelHost, _event: &mut FluidLevelChangeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("fluid_level_change", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn fluid_passage(&self, _level: &dyn LevelHost, _event: &mut FluidPassageEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("fluid_passage", "{}");
    }

    fn fluid_place_block(&self, _level: &dyn LevelHost, _event: &mut FluidPlaceBlockEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("fluid_place_block", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn fluid_tick(&self, _level: &dyn LevelHost, _event: &mut FluidTickEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("fluid_tick", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn food_level_changed(&self, _host: &mut dyn ServerHost, _event: &mut FoodLevelChangedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("food_level_changed", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn frame_graph_setup(&self, _host: &dyn ClientHost, _event: &mut FrameGraphSetupEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("frame_graph_setup", "{}");
    }

    fn framerate_limit(&self, _host: &dyn ClientHost, _event: &mut FramerateLimitEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("framerate_limit", "{}");
    }

    fn game_shutting_down(&self, _host: HostSide, _event: &mut GameShuttingDownEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("game_shutting_down", "{}");
    }

    fn gaze_disguise(&self, _host: &dyn Host, _event: &mut GazeDisguiseEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("gaze_disguise", "{}");
    }

    fn get_enchantment_level(&self, _event: &mut GetEnchantmentLevelEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("get_enchantment_level", "{}");
    }

    fn grindstone_place(&self, _host: &mut dyn ServerHost, _event: &mut GrindstonePlaceEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("grindstone_place", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn grindstone_take(&self, _host: &mut dyn ServerHost, _event: &mut GrindstoneTakeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("grindstone_take", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn gui_layer_pre(&self, _host: &dyn ClientHost, _event: &mut GuiLayerPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("gui_layer_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn hanging_break(&self, _host: &mut dyn ServerHost, _event: &mut HangingBreakEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("hanging_break", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn hanging_place(&self, _host: &mut dyn ServerHost, _event: &mut HangingPlaceEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("hanging_place", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn hopper_pickup_item(&self, _level: &dyn LevelHost, _event: &mut HopperPickupItemEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("hopper_pickup_item", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn interaction_key_mapping_triggered(&self, _host: &mut dyn ClientHost, _event: &mut InteractionKeyMappingTriggeredEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("interaction_key_mapping_triggered", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn inventory_block_start(&self, _host: &mut dyn ServerHost, _event: &mut InventoryBlockStartEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("inventory_block_start", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn inventory_move_item(&self, _host: &dyn Host, _event: &mut InventoryMoveItemEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("inventory_move_item", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn is_valid_book_shelf(&self, _host: &dyn Host, _event: &mut IsValidBookShelfEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("is_valid_book_shelf", "{}");
    }

    fn item_attribute_modifier(&self, _event: &mut ItemAttributeModifierEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("item_attribute_modifier", "{}");
    }

    fn item_consumption_teleport(&self, _host: &mut dyn ServerHost, _event: &mut ItemConsumptionTeleportEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("item_consumption_teleport", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn item_smelted(&self, _host: HostSide, _event: &mut ItemSmeltedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("item_smelted", "{}");
    }

    fn item_toss(&self, _host: &mut dyn ServerHost, _event: &mut ItemTossEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("item_toss", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn items(&self, _context: &RegistrationContext, _event: &mut ItemsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("items", "{}");
    }

    fn key_mapping_pre(&self, _host: &mut dyn ClientHost, _event: &mut KeyMappingPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("key_mapping_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn leaves_decay(&self, _level: &dyn LevelHost, _event: &mut LeavesDecayEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("leaves_decay", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn left_click_block(&self, _host: &mut dyn ServerHost, _event: &mut LeftClickBlockEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("left_click_block", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn level_load(&self, _host: &mut dyn ServerHost, _event: &mut LevelLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("level_load", "{}");
    }

    fn level_save(&self, _host: &mut dyn ServerHost, _event: &mut LevelSaveEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("level_save", "{}");
    }

    fn level_tick_post(&self, _host: HostSide, _event: &mut LevelTickPostEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("level_tick_post", "{}");
    }

    fn level_tick_pre(&self, _host: HostSide, _event: &mut LevelTickPreEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("level_tick_pre", "{}");
    }

    fn level_unload(&self, _host: &mut dyn ServerHost, _event: &mut LevelUnloadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("level_unload", "{}");
    }

    fn lightning_strike(&self, _host: &mut dyn ServerHost, _event: &mut LightningStrikeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("lightning_strike", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_change_target(&self, _host: &dyn Host, _event: &mut LivingChangeTargetEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_change_target", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_conversion_pre(&self, _host: &mut dyn ServerHost, _event: &mut LivingConversionPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_conversion_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_damage_post(&self, _level: &mut dyn HitHost, _event: &mut LivingDamagePostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_damage_post", "{}");
    }

    fn living_damage_pre(&self, _level: &mut dyn HitHost, _event: &mut LivingDamagePreEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_damage_pre", "{}");
    }

    fn living_death(&self, _host: &mut dyn ServerHost, _event: &mut LivingDeathEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_death", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_death_message(&self, _host: &mut dyn ServerHost, _event: &mut LivingDeathMessageEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_death_message", "{}");
    }

    fn living_death_protection(&self, _level: &mut dyn HitHost, _event: &mut LivingDeathProtectionEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_death_protection", "{}");
    }

    fn living_destroy_block(&self, _host: &mut dyn ServerHost, _event: &mut LivingDestroyBlockEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_destroy_block", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_drops(&self, _host: &mut dyn ServerHost, _event: &mut LivingDropsEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_drops", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_drown(&self, _context: &dyn LoopContext, _event: &mut LivingDrownEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_drown", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_entity_use_item_finish(&self, _host: HostSide, _event: &mut LivingEntityUseItemFinishEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_entity_use_item_finish", "{}");
    }

    fn living_entity_use_item_start(&self, _host: HostSide, _event: &mut LivingEntityUseItemStartEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_entity_use_item_start", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_entity_use_item_stop(&self, _host: HostSide, _event: &mut LivingEntityUseItemStopEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_entity_use_item_stop", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_entity_use_item_tick(&self, _host: HostSide, _event: &mut LivingEntityUseItemTickEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_entity_use_item_tick", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_experience_drop(&self, _host: &mut dyn ServerHost, _event: &mut LivingExperienceDropEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_experience_drop", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_fall(&self, _context: &dyn LoopContext, _event: &mut LivingFallEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_fall", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_flying_speed(&self, _context: &dyn LoopContext, _event: &mut LivingFlyingSpeedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_flying_speed", "{}");
    }

    fn living_get_projectile(&self, _host: HostSide, _event: &mut LivingGetProjectileEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_get_projectile", "{}");
    }

    fn living_heal(&self, _context: &dyn LoopContext, _event: &mut LivingHealEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_heal", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_incoming_damage(&self, _level: &mut dyn HitHost, _event: &mut LivingIncomingDamageEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_incoming_damage", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_jump(&self, _context: &dyn LoopContext, _event: &mut LivingJumpEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_jump", "{}");
    }

    fn living_jump_power(&self, _context: &dyn LoopContext, _event: &mut LivingJumpPowerEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_jump_power", "{}");
    }

    fn living_knockback(&self, _level: &mut dyn LevelRandomHost, _event: &mut LivingKnockbackEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_knockback", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_model_posed(&self, _context: &dyn LoopContext, _event: &mut LivingModelPosedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_model_posed", "{}");
    }

    fn living_shield_block(&self, _level: &mut dyn HitHost, _event: &mut LivingShieldBlockEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_shield_block", "{}");
    }

    fn living_speed(&self, _context: &dyn LoopContext, _event: &mut LivingSpeedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_speed", "{}");
    }

    fn living_travel(&self, _context: &dyn LoopContext, _event: &mut LivingTravelEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_travel", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_travel_moved(&self, _context: &dyn LoopContext, _event: &mut LivingTravelMovedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_travel_moved", "{}");
    }

    fn living_use_totem(&self, _level: &mut dyn HitHost, _event: &mut LivingUseTotemEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("living_use_totem", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_visibility(&self, _host: &dyn Host, _event: &mut LivingVisibilityEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("living_visibility", "{}");
    }

    fn loot_drops(&self, _host: &mut dyn ServerHost, _event: &mut LootDropsEvent<'_, '_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("loot_drops", "{}");
    }

    fn loot_table_load(&self, _context: &dyn DataLoadContext, _event: &mut LootTableLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("loot_table_load", "{}");
    }

    fn map_decoration_types(&self, _context: &RegistrationContext, _event: &mut MapDecorationTypesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("map_decoration_types", "{}");
    }

    fn map_decorations(&self, _host: &dyn ClientHost, _event: &mut MapDecorationsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("map_decorations", "{}");
    }

    fn menu_links(&self, _host: &mut dyn ServerHost, _event: &mut MenuLinksEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("menu_links", "{}");
    }

    fn mob_despawn(&self, _host: &dyn Host, _event: &mut MobDespawnEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("mob_despawn", "{}");
    }

    fn mob_effect_expired(&self, _host: &dyn Host, _event: &mut MobEffectExpiredEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("mob_effect_expired", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn mob_effect_remove(&self, _host: &mut dyn ServerHost, _event: &mut MobEffectRemoveEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("mob_effect_remove", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn mob_spawn_placement_check(&self, _host: &dyn Host, _event: &mut MobSpawnPlacementCheckEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("mob_spawn_placement_check", "{}");
    }

    fn mob_spawn_position_check(&self, _host: &dyn Host, _event: &mut MobSpawnPositionCheckEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("mob_spawn_position_check", "{}");
    }

    fn mob_split(&self, _host: &mut dyn ServerHost, _event: &mut MobSplitEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("mob_split", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn mod_mismatch(&self, _host: HostSide, _event: &mut ModMismatchEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("mod_mismatch", "{}");
    }

    fn modify_custom_spawners(&self, _host: &dyn Host, _event: &mut ModifyCustomSpawnersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("modify_custom_spawners", "{}");
    }

    fn modify_default_components(&self, _context: &dyn DataLoadContext, _event: &mut ModifyDefaultComponentsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("modify_default_components", "{}");
    }

    fn moisture_change(&self, _level: &dyn LevelHost, _event: &mut MoistureChangeEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("moisture_change", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn mouse_button_pre(&self, _host: &mut dyn ClientHost, _event: &mut MouseButtonPreEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("mouse_button_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn mouse_scrolling(&self, _host: &mut dyn ClientHost, _event: &mut MouseScrollingEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("mouse_scrolling", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn music_layers(&self, _host: &dyn ClientHost, _event: &mut MusicLayersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("music_layers", "{}");
    }

    fn neighbor_notify(&self, _level: &dyn LevelHost, _event: &mut NeighborNotifyEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("neighbor_notify", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn note_block_change(&self, _level: &dyn LevelHost, _event: &mut NoteBlockChangeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("note_block_change", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn note_block_play(&self, _level: &dyn LevelHost, _event: &mut NoteBlockPlayEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("note_block_play", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn permissions_changed(&self, _host: &mut dyn ServerHost, _event: &mut PermissionsChangedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("permissions_changed", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn pickup_xp(&self, _host: &mut dyn ServerHost, _event: &mut PickupXpEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("pickup_xp", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn piston_post(&self, _level: &dyn LevelHost, _event: &mut PistonPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("piston_post", "{}");
    }

    fn piston_pre(&self, _level: &dyn LevelHost, _event: &mut PistonPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("piston_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn play_level_sound_at_entity(&self, _host: HostSide, _event: &mut PlayLevelSoundAtEntityEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("play_level_sound_at_entity", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn play_level_sound_at_position(&self, _host: HostSide, _event: &mut PlayLevelSoundAtPositionEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("play_level_sound_at_position", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn play_sound_source(&self, _context: &dyn LoopContext, _event: &mut PlaySoundSourceEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("play_sound_source", "{}");
    }

    fn play_streaming_source(&self, _context: &dyn LoopContext, _event: &mut PlayStreamingSourceEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("play_streaming_source", "{}");
    }

    fn player_arm_swing(&self, _host: &mut dyn ServerHost, _event: &mut PlayerArmSwingEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_arm_swing", "{}");
    }

    fn player_attack_cooldown_reset(&self, _host: &mut dyn ServerHost, _event: &mut PlayerAttackCooldownResetEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_attack_cooldown_reset", "{}");
    }

    fn player_bed_enter(&self, _host: &mut dyn ServerHost, _event: &mut PlayerBedEnterEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_bed_enter", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_break_speed(&self, _host: HostSide, _event: &mut PlayerBreakSpeedEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_break_speed", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_bucket_entity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerBucketEntityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_bucket_entity", "{}");
    }

    fn player_command(&self, _host: &mut dyn ServerHost, _event: &mut PlayerCommandEvent<'_, '_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_command", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_destroy_item(&self, _host: HostSide, _event: &mut PlayerDestroyItemEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_destroy_item", "{}");
    }

    fn player_destroyed_block(&self, _host: HostSide, _event: &mut PlayerDestroyedBlockEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_destroyed_block", "{}");
    }

    fn player_edit_book(&self, _host: &mut dyn ServerHost, _event: &mut PlayerEditBookEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_edit_book", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_exp_cooldown_change(&self, _host: &mut dyn ServerHost, _event: &mut PlayerExpCooldownChangeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_exp_cooldown_change", "{}");
    }

    fn player_fish(&self, _host: &mut dyn ServerHost, _event: &mut PlayerFishEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_fish", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_game_mode_changed(&self, _host: &mut dyn ServerHost, _event: &mut PlayerGameModeChangedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_game_mode_changed", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_handshake(&self, _host: &mut dyn ServerHost, _event: &mut PlayerHandshakeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_handshake", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_harvest_check(&self, _host: HostSide, _event: &mut PlayerHarvestCheckEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_harvest_check", "{}");
    }

    fn player_heart_type(&self, _host: &mut dyn ClientHost, _event: &mut PlayerHeartTypeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_heart_type", "{}");
    }

    fn player_input(&self, _host: &mut dyn ServerHost, _event: &mut PlayerInputEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_input", "{}");
    }

    fn player_item_cooldown(&self, _host: &mut dyn ServerHost, _event: &mut PlayerItemCooldownEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_item_cooldown", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_item_frame_change(&self, _host: &mut dyn ServerHost, _event: &mut PlayerItemFrameChangeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_item_frame_change", "{}");
    }

    fn player_level_change(&self, _host: &mut dyn ServerHost, _event: &mut PlayerLevelChangeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_level_change", "{}");
    }

    fn player_login_profile(&self, _host: &mut dyn ServerHost, _event: &mut PlayerLoginProfileEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_login_profile", "{}");
    }

    fn player_move(&self, _host: &mut dyn ServerHost, _event: &mut PlayerMoveEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_move", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_name_entity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerNameEntityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_name_entity", "{}");
    }

    fn player_name_format(&self, _context: &dyn LoopContext, _event: &mut PlayerNameFormatEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_name_format", "{}");
    }

    fn player_passage_cross(&self, _host: &mut dyn ServerHost, _event: &mut PlayerPassageCrossEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_passage_cross", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_pick_item(&self, _host: &mut dyn ServerHost, _event: &mut PlayerPickItemEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_pick_item", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_recipe_discovered(&self, _host: &mut dyn ServerHost, _event: &mut PlayerRecipeDiscoveredEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_recipe_discovered", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_set_spawn(&self, _host: &mut dyn ServerHost, _event: &mut PlayerSetSpawnEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_set_spawn", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_shear_entity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerShearEntityEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_shear_entity", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_start_spectating_entity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerStartSpectatingEntityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_start_spectating_entity", "{}");
    }

    fn player_start_tracking(&self, _host: &mut dyn ServerHost, _event: &mut PlayerStartTrackingEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_start_tracking", "{}");
    }

    fn player_stat_award(&self, _host: &mut dyn ServerHost, _event: &mut PlayerStatAwardEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_stat_award", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_stays_on_ground_surface(&self, _context: &dyn LoopContext, _event: &mut PlayerStaysOnGroundSurfaceEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_stays_on_ground_surface", "{}");
    }

    fn player_stop_spectating_entity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerStopSpectatingEntityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_stop_spectating_entity", "{}");
    }

    fn player_stop_tracking(&self, _host: &mut dyn ServerHost, _event: &mut PlayerStopTrackingEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_stop_tracking", "{}");
    }

    fn player_swap_hands(&self, _host: &mut dyn ServerHost, _event: &mut PlayerSwapHandsEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_swap_hands", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_switch_hotbar_slot_pre(&self, _host: &mut dyn ServerHost, _event: &mut PlayerSwitchHotbarSlotPreEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_switch_hotbar_slot_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_tab_list_name_format(&self, _context: &dyn LoopContext, _event: &mut PlayerTabListNameFormatEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_tab_list_name_format", "{}");
    }

    fn player_teleport_end_gateway(&self, _host: &mut dyn ServerHost, _event: &mut PlayerTeleportEndGatewayEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_teleport_end_gateway", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_tick_post(&self, _host: HostSide, _event: &mut PlayerTickPostEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_tick_post", "{}");
    }

    fn player_tick_pre(&self, _host: HostSide, _event: &mut PlayerTickPreEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_tick_pre", "{}");
    }

    fn player_toggle_entity_age_lock(&self, _host: &mut dyn ServerHost, _event: &mut PlayerToggleEntityAgeLockEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_toggle_entity_age_lock", "{}");
    }

    fn player_toggle_flight(&self, _host: &mut dyn ServerHost, _event: &mut PlayerToggleFlightEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_toggle_flight", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_turn(&self, _host: &dyn ClientHost, _event: &mut PlayerTurnEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_turn", "{}");
    }

    fn player_unleash_entity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerUnleashEntityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_unleash_entity", "{}");
    }

    fn player_velocity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerVelocityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("player_velocity", "{}");
    }

    fn player_xp_change(&self, _host: &mut dyn ServerHost, _event: &mut PlayerXpChangeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_xp_change", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_xp_level_change(&self, _host: &mut dyn ServerHost, _event: &mut PlayerXpLevelChangeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("player_xp_level_change", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn portal_spawn(&self, _level: &dyn LevelHost, _event: &mut PortalSpawnEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("portal_spawn", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn potential_spawns(&self, _host: &dyn Host, _event: &mut PotentialSpawnsEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("potential_spawns", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn potion_brew_pre(&self, _host: &mut dyn ServerHost, _event: &mut PotionBrewPreEvent<'_, '_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("potion_brew_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn prepare_render_buffers(&self, _host: &dyn ClientHost, _event: &mut PrepareRenderBuffersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("prepare_render_buffers", "{}");
    }

    fn projectile_impact(&self, _host: &mut dyn ServerHost, _event: &mut ProjectileImpactEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("projectile_impact", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn recipe_book_categories(&self, _host: HostSide, _event: &mut RecipeBookCategoriesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("recipe_book_categories", "{}");
    }

    fn recipe_property_sets(&self, _context: &dyn DataLoadContext, _event: &mut RecipePropertySetsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("recipe_property_sets", "{}");
    }

    fn recipe_sources(&self, _host: &mut dyn ServerHost, _event: &mut RecipeSourcesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("recipe_sources", "{}");
    }

    fn register_block_state_models(&self, _context: &RegistrationContext, _event: &mut RegisterBlockStateModelsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_block_state_models", "{}");
    }

    fn register_block_tint_sources(&self, _context: &RegistrationContext, _event: &mut RegisterBlockTintSourcesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_block_tint_sources", "{}");
    }

    fn register_cauldron_fluid_content(&self, _context: &RegistrationContext, _event: &mut RegisterCauldronFluidContentEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_cauldron_fluid_content", "{}");
    }

    fn register_cauldron_interaction(&self, _context: &RegistrationContext, _event: &mut RegisterCauldronInteractionEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_cauldron_interaction", "{}");
    }

    fn register_client_commands(&self, _host: &mut dyn ClientHost, _event: &mut RegisterClientCommandsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_client_commands", "{}");
    }

    fn register_client_item_extensions(&self, _context: &RegistrationContext, _event: &mut RegisterClientItemExtensionsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_client_item_extensions", "{}");
    }

    fn register_client_tooltip_component_factories(&self, _context: &RegistrationContext, _event: &mut RegisterClientTooltipComponentFactoriesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_client_tooltip_component_factories", "{}");
    }

    fn register_color_resolvers(&self, _context: &RegistrationContext, _event: &mut RegisterColorResolversEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_color_resolvers", "{}");
    }

    fn register_commands(&self, _host: &mut dyn ServerHost, _event: &mut RegisterCommandsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_commands", "{}");
    }

    fn register_debug_entries(&self, _context: &RegistrationContext, _event: &mut RegisterDebugEntriesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_debug_entries", "{}");
    }

    fn register_debug_renderers(&self, _context: &RegistrationContext, _event: &mut RegisterDebugRenderersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_debug_renderers", "{}");
    }

    fn register_dimension_transition_screen(&self, _context: &RegistrationContext, _event: &mut RegisterDimensionTransitionScreenEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_dimension_transition_screen", "{}");
    }

    fn register_enchantment_effects(&self, _context: &RegistrationContext, _event: &mut RegisterEnchantmentEffectsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_enchantment_effects", "{}");
    }

    fn register_entity_layers(&self, _context: &RegistrationContext, _event: &mut RegisterEntityLayersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_entity_layers", "{}");
    }

    fn register_entity_renderers(&self, _context: &RegistrationContext, _event: &mut RegisterEntityRenderersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_entity_renderers", "{}");
    }

    fn register_entity_spectator_shaders(&self, _context: &RegistrationContext, _event: &mut RegisterEntitySpectatorShadersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_entity_spectator_shaders", "{}");
    }

    fn register_fluid_models(&self, _context: &RegistrationContext, _event: &mut RegisterFluidModelsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_fluid_models", "{}");
    }

    fn register_game_tests(&self, _host: &dyn Host, _event: &mut RegisterGameTestsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_game_tests", "{}");
    }

    fn register_gui_layers(&self, _context: &RegistrationContext, _event: &mut RegisterGuiLayersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_gui_layers", "{}");
    }

    fn register_item_models(&self, _context: &RegistrationContext, _event: &mut RegisterItemModelsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_item_models", "{}");
    }

    fn register_item_tint_sources(&self, _context: &RegistrationContext, _event: &mut RegisterItemTintSourcesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_item_tint_sources", "{}");
    }

    fn register_json_animation_types(&self, _context: &RegistrationContext, _event: &mut RegisterJsonAnimationTypesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_json_animation_types", "{}");
    }

    fn register_layer_definitions(&self, _context: &RegistrationContext, _event: &mut RegisterLayerDefinitionsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_layer_definitions", "{}");
    }

    fn register_model_loaders(&self, _context: &RegistrationContext, _event: &mut RegisterModelLoadersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_model_loaders", "{}");
    }

    fn register_particle_groups(&self, _context: &RegistrationContext, _event: &mut RegisterParticleGroupsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_particle_groups", "{}");
    }

    fn register_particle_providers(&self, _context: &RegistrationContext, _event: &mut RegisterParticleProvidersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_particle_providers", "{}");
    }

    fn register_pipeline_modifiers(&self, _context: &RegistrationContext, _event: &mut RegisterPipelineModifiersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_pipeline_modifiers", "{}");
    }

    fn register_preset_editors(&self, _context: &RegistrationContext, _event: &mut RegisterPresetEditorsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_preset_editors", "{}");
    }

    fn register_range_select_item_model_property(&self, _context: &RegistrationContext, _event: &mut RegisterRangeSelectItemModelPropertyEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_range_select_item_model_property", "{}");
    }

    fn register_render_controls(&self, _context: &RegistrationContext, _event: &mut RegisterRenderControlsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_render_controls", "{}");
    }

    fn register_render_pipelines(&self, _context: &RegistrationContext, _event: &mut RegisterRenderPipelinesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_render_pipelines", "{}");
    }

    fn register_render_state_modifiers(&self, _context: &RegistrationContext, _event: &mut RegisterRenderStateModifiersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_render_state_modifiers", "{}");
    }

    fn register_select_item_model_property(&self, _context: &RegistrationContext, _event: &mut RegisterSelectItemModelPropertyEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_select_item_model_property", "{}");
    }

    fn register_special_model_renderer(&self, _context: &RegistrationContext, _event: &mut RegisterSpecialModelRendererEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_special_model_renderer", "{}");
    }

    fn register_sprite_sources(&self, _context: &RegistrationContext, _event: &mut RegisterSpriteSourcesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_sprite_sources", "{}");
    }

    fn register_texture_atlases(&self, _context: &RegistrationContext, _event: &mut RegisterTextureAtlasesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_texture_atlases", "{}");
    }

    fn register_villager_professions(&self, _context: &RegistrationContext, _event: &mut RegisterVillagerProfessionsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("register_villager_professions", "{}");
    }

    fn render_arm(&self, _host: &dyn ClientHost, _event: &mut RenderArmEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("render_arm", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_fog(&self, _host: &dyn ClientHost, _event: &mut RenderFogEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("render_fog", "{}");
    }

    fn render_frame_post(&self, _host: &mut dyn ClientHost, _event: &mut RenderFramePostEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("render_frame_post", "{}");
    }

    fn render_frame_pre(&self, _host: &mut dyn ClientHost, _event: &mut RenderFramePreEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("render_frame_pre", "{}");
    }

    fn render_gui_post(&self, _host: &dyn ClientHost, _event: &mut RenderGuiPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("render_gui_post", "{}");
    }

    fn render_gui_pre(&self, _host: &dyn ClientHost, _event: &mut RenderGuiPreEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("render_gui_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_hand(&self, _host: &dyn ClientHost, _event: &mut RenderHandEvent<'_, '_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("render_hand", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_item_in_frame(&self, _host: &dyn ClientHost, _event: &mut RenderItemInFrameEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("render_item_in_frame", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_level_stage(&self, _host: &dyn ClientHost, _event: &mut RenderLevelStageEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("render_level_stage", "{}");
    }

    fn render_living_post(&self, _host: &dyn ClientHost, _event: &mut RenderLivingPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("render_living_post", "{}");
    }

    fn render_living_pre(&self, _host: &dyn ClientHost, _event: &mut RenderLivingPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("render_living_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_name_tag_can_render(&self, _host: &dyn ClientHost, _event: &mut RenderNameTagCanRenderEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("render_name_tag_can_render", "{}");
    }

    fn render_name_tag_do_render(&self, _host: &dyn ClientHost, _event: &mut RenderNameTagDoRenderEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("render_name_tag_do_render", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_player_post(&self, _host: &dyn ClientHost, _event: &mut RenderPlayerPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("render_player_post", "{}");
    }

    fn render_player_pre(&self, _host: &dyn ClientHost, _event: &mut RenderPlayerPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("render_player_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_tooltip_gather_components(&self, _host: &dyn ClientHost, _event: &mut RenderTooltipGatherComponentsEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("render_tooltip_gather_components", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_tooltip_pre(&self, _host: &dyn ClientHost, _event: &mut RenderTooltipPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("render_tooltip_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_tooltip_texture(&self, _host: &dyn ClientHost, _event: &mut RenderTooltipTextureEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("render_tooltip_texture", "{}");
    }

    fn render_view_transform(&self, _host: &dyn ClientHost, _event: &mut RenderViewTransformEvent<'_, '_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("render_view_transform", "{}");
    }

    fn resolve_player_skin(&self, _host: &dyn ClientHost, _event: &mut ResolvePlayerSkinEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("resolve_player_skin", "{}");
    }

    fn right_click_block(&self, _host: HostSide, _event: &mut RightClickBlockEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("right_click_block", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn right_click_item(&self, _host: HostSide, _event: &mut RightClickItemEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("right_click_item", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_char_typed_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenCharTypedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_char_typed_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_exclusion_areas(&self, _host: &dyn ClientHost, _event: &mut ScreenExclusionAreasEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("screen_exclusion_areas", "{}");
    }

    fn screen_init_pre(&self, _host: &dyn ClientHost, _event: &mut ScreenInitPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_init_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_key_pressed_post(&self, _host: &mut dyn ClientHost, _event: &mut ScreenKeyPressedPostEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_key_pressed_post", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_key_pressed_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenKeyPressedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_key_pressed_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_key_released_post(&self, _host: &mut dyn ClientHost, _event: &mut ScreenKeyReleasedPostEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_key_released_post", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_key_released_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenKeyReleasedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_key_released_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_mouse_button_pressed_post(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseButtonPressedPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("screen_mouse_button_pressed_post", "{}");
    }

    fn screen_mouse_button_pressed_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseButtonPressedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_mouse_button_pressed_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_mouse_button_released_post(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseButtonReleasedPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("screen_mouse_button_released_post", "{}");
    }

    fn screen_mouse_button_released_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseButtonReleasedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_mouse_button_released_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_mouse_dragged_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseDraggedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_mouse_dragged_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_mouse_moved_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseMovedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_mouse_moved_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_mouse_scrolled_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseScrolledPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_mouse_scrolled_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_preedit_pre(&self, _host: &dyn ClientHost, _event: &mut ScreenPreeditPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_preedit_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_render_background(&self, _host: &dyn ClientHost, _event: &mut ScreenRenderBackgroundEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("screen_render_background", "{}");
    }

    fn screen_render_foreground(&self, _host: &dyn ClientHost, _event: &mut ScreenRenderForegroundEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("screen_render_foreground", "{}");
    }

    fn screen_render_inventory_mob_effects(&self, _host: &dyn ClientHost, _event: &mut ScreenRenderInventoryMobEffectsEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_render_inventory_mob_effects", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_render_post(&self, _host: &dyn ClientHost, _event: &mut ScreenRenderPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("screen_render_post", "{}");
    }

    fn screen_render_pre(&self, _host: &dyn ClientHost, _event: &mut ScreenRenderPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_render_pre", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_room(&self, _host: &dyn ClientHost, _event: &mut ScreenRoomEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("screen_room", "{}");
    }

    fn screen_transparent_background(&self, _host: &dyn ClientHost, _event: &mut ScreenTransparentBackgroundEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screen_transparent_background", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn screenshot(&self, _host: &mut dyn ClientHost, _event: &mut ScreenshotEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("screenshot", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn server_chat(&self, _host: &mut dyn ServerHost, _event: &mut ServerChatEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("server_chat", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn server_level_event(&self, _host: &mut dyn ServerHost, _event: &mut ServerLevelEventEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("server_level_event", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn setting_changed(&self, _host: &dyn Host, _event: &mut SettingChangedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("setting_changed", "{}");
    }

    fn sign_changed(&self, _host: &mut dyn ServerHost, _event: &mut SignChangedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("sign_changed", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn sleep_finished_time(&self, _host: &mut dyn ServerHost, _event: &mut SleepFinishedTimeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("sleep_finished_time", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn sleep_skip_night(&self, _host: &mut dyn ServerHost, _event: &mut SleepSkipNightEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("sleep_skip_night", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn sleep_status_announce(&self, _host: &mut dyn ServerHost, _event: &mut SleepStatusAnnounceEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("sleep_status_announce", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn sleepers_needed(&self, _host: &dyn Host, _event: &mut SleepersNeededEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("sleepers_needed", "{}");
    }

    fn sound_engine_load(&self, _context: &dyn LoopContext, _event: &mut SoundEngineLoadEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("sound_engine_load", "{}");
    }

    fn spawner_active(&self, _host: &dyn Host, _event: &mut SpawnerActiveEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("spawner_active", "{}");
    }

    fn sponge_absorb(&self, _level: &dyn LevelHost, _event: &mut SpongeAbsorbEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("sponge_absorb", "{}");
    }

    fn spread_players_teleport(&self, _host: &mut dyn ServerHost, _event: &mut SpreadPlayersTeleportEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("spread_players_teleport", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn standalone_models(&self, _context: &RegistrationContext, _event: &mut StandaloneModelsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("standalone_models", "{}");
    }

    fn substitute_inline_images(&self, _host: &dyn ClientHost, _event: &mut SubstituteInlineImagesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("substitute_inline_images", "{}");
    }

    fn sweep_attack(&self, _host: HostSide, _event: &mut SweepAttackEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("sweep_attack", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn tab_complete(&self, _host: &mut dyn ServerHost, _event: &mut TabCompleteEvent<'_, '_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("tab_complete", "{}");
    }

    fn tags_updated(&self, _context: &dyn ReloadContext, _event: &mut TagsUpdatedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("tags_updated", "{}");
    }

    fn teleport_command(&self, _host: &mut dyn ServerHost, _event: &mut TeleportCommandEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("teleport_command", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn tick_target_millis(&self, _host: &dyn ClientHost, _event: &mut TickTargetMillisEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("tick_target_millis", "{}");
    }

    fn tick_weather_effects(&self, _host: &dyn ClientHost, _event: &mut TickWeatherEffectsEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("tick_weather_effects", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn time_skip(&self, _host: &mut dyn ServerHost, _event: &mut TimeSkipEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("time_skip", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn tnt_primed(&self, _host: &mut dyn ServerHost, _event: &mut TntPrimedEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("tnt_primed", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn toast_add(&self, _host: &dyn ClientHost, _event: &mut ToastAddEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("toast_add", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn trade_with_villager(&self, _host: &mut dyn ServerHost, _event: &mut TradeWithVillagerEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("trade_with_villager", "{}");
    }

    fn use_item_on_block(&self, _host: HostSide, _event: &mut UseItemOnBlockEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("use_item_on_block", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn vanilla_game_event(&self, _host: &mut dyn ServerHost, _event_: &mut VanillaGameEventEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("vanilla_game_event", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn vehicle_damage(&self, _host: &mut dyn ServerHost, _event: &mut VehicleDamageEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("vehicle_damage", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn viewed_level_sound(&self, _host: &mut dyn ClientHost, _event: &mut ViewedLevelSoundEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("viewed_level_sound", "{}");
    }

    fn village_siege(&self, _host: &mut dyn ServerHost, _event: &mut VillageSiegeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("village_siege", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn weather_change(&self, _host: &mut dyn ServerHost, _event: &mut WeatherChangeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("weather_change", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn wind_burst(&self, _host: &mut dyn ServerHost, _event: &mut WindBurstEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = fire_hook_json("wind_burst", "{}");
    }

    // --- Final 5 Hooks methods (100% of impl Hooks for DustBridge covered) ---

    fn ingredient(&self, _context: &dyn DataLoadContext, _event: &mut IngredientEvent<'_>) -> Option<IngredientDefinition> {
        let _ = fire_hook_json("ingredient", "{}");
        None
    }

    fn item_fished(&self, _host: &mut dyn ServerHost, _event: &mut ItemFishedEvent<'_, '_>) -> Flow {
        if fire_hook_json("item_fished", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_commands_sent(&self, _host: &dyn Host, _event: &mut PlayerCommandsSentEvent<'_>) -> Option<CommandTreeSelection> {
        let _ = fire_hook_json("player_commands_sent", "{}");
        None
    }

    fn screen_opening(&self, _host: &dyn ClientHost, _event: &mut ScreenOpeningEvent<'_>) -> Option<ScreenOpening> {
        let _ = fire_hook_json("screen_opening", "{}");
        None
    }

    fn section_visibility(&self, _host: &dyn ClientHost, _event: &mut SectionVisibilityEvent<'_>) -> Option<SectionVisibility> {
        let _ = fire_hook_json("section_visibility", "{}");
        None
    }

    fn can_continue_sleeping(&self, _host: &mut dyn mod_api::ServerHost, _event: &mut mod_api::CanContinueSleepingEvent<'_>) -> Option<bool> {
        let _ = fire_hook_json("can_continue_sleeping", "{}");
        None
    }

    fn can_eat(&self, _host: &dyn mod_api::Host, _event: &mut mod_api::CanEatEvent<'_>) -> Option<bool> {
        let _ = fire_hook_json("can_eat", "{}");
        None
    }

    fn can_start_swimming(&self, _host: &dyn mod_api::Host, _event: &mut mod_api::CanStartSwimmingEvent) -> Option<bool> {
        let _ = fire_hook_json("can_start_swimming", "{}");
        None
    }

    fn client_identity(&self, _context: &dyn mod_api::ClientIdentityHost, _event: &mut mod_api::ClientIdentityEvent) -> Option<mod_api::ClientIdentity> {
        let _ = fire_hook_json("client_identity", "{}");
        None
    }

    fn dragon_fight_won(&self, _host: &dyn mod_api::Host, _event: &mut mod_api::DragonFightWonEvent) -> Option<bool> {
        let _ = fire_hook_json("dragon_fight_won", "{}");
        None
    }

    fn entity_interact(&self, _host: mod_api::HostSide, _event: &mut mod_api::EntityInteractEvent<'_>) -> Option<mod_api::InteractionResult> {
        let _ = fire_hook_json("entity_interact", "{}");
        None
    }

    fn fishing_medium(&self, _host: mod_api::HostSide, _event: &mut mod_api::FishingMediumEvent) -> Option<mod_api::FishingMedium> {
        let _ = fire_hook_json("fishing_medium", "{}");
        None
    }

    fn get_arm_pose(&self, _host: &dyn mod_api::ClientHost, _event: &mut mod_api::GetArmPoseEvent<'_>) -> Option<mod_api::ArmPose> {
        let _ = fire_hook_json("get_arm_pose", "{}");
        None
    }

    fn item_stacked_on_other(&self, _host: mod_api::HostSide, _event: &mut mod_api::ItemStackedOnOtherEvent<'_, '_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if fire_hook_json("item_stacked_on_other", "{}") { Flow::Continue } else { Flow::Cancel }
    }

    fn menu_extra_data(&self, _host: &mut dyn mod_api::ServerHost, _event: &mut mod_api::MenuExtraDataEvent<'_>) -> Option<Vec<u8>> {
        let _ = fire_hook_json("menu_extra_data", "{}");
        None
    }

    fn mob_effect_applicable(&self, _host: &mut dyn mod_api::ServerHost, _event: &mut mod_api::MobEffectApplicableEvent) -> Option<mod_api::EffectApplicable> {
        let _ = fire_hook_json("mob_effect_applicable", "{}");
        None
    }

    fn player_spawn_phantoms(&self, _host: &mut dyn mod_api::ServerHost, _event: &mut mod_api::PlayerSpawnPhantomsEvent<'_>) -> Option<mod_api::PhantomSpawnResult> {
        let _ = fire_hook_json("player_spawn_phantoms", "{}");
        None
    }

    fn prepare_item_craft(&self, _host: &mut dyn mod_api::ServerHost, _event: &mut mod_api::PrepareItemCraftEvent<'_>) -> Option<mod_api::ItemStack> {
        let _ = fire_hook_json("prepare_item_craft", "{}");
        None
    }

    fn prepare_smithing(&self, _host: &mut dyn mod_api::ServerHost, _event: &mut mod_api::PrepareSmithingEvent<'_>) -> Option<mod_api::ItemStack> {
        let _ = fire_hook_json("prepare_smithing", "{}");
        None
    }
}
