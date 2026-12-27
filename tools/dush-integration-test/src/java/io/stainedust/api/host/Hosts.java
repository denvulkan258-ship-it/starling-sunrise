package io.stainedust.api.host;

import io.stainedust.api.DustApi;

/** Registro de todos os hosts da API DUSH. */
public final class Hosts {
    private Hosts() {}
    /** Host AdvancementsServerHost (lado: server). */
    public static final Class<AdvancementsServerHost> ADVANCEMENTSSERVERHOST = AdvancementsServerHost.class;
    /** Host AudioClientHost (lado: client). */
    public static final Class<AudioClientHost> AUDIOCLIENTHOST = AudioClientHost.class;
    /** Host BlockEntitiesHost (lado: both). */
    public static final Class<BlockEntitiesHost> BLOCKENTITIESHOST = BlockEntitiesHost.class;
    /** Host BlockEntitiesBackend (lado: both). */
    public static final Class<BlockEntitiesBackend> BLOCKENTITIESBACKEND = BlockEntitiesBackend.class;
    /** Host BlockEntitiesBackendMut (lado: server). */
    public static final Class<BlockEntitiesBackendMut> BLOCKENTITIESBACKENDMUT = BlockEntitiesBackendMut.class;
    /** Host BlockStatesHost (lado: both). */
    public static final Class<BlockStatesHost> BLOCKSTATESHOST = BlockStatesHost.class;
    /** Host BlockStatesBackend (lado: both). */
    public static final Class<BlockStatesBackend> BLOCKSTATESBACKEND = BlockStatesBackend.class;
    /** Host BossBarsServerHost (lado: server). */
    public static final Class<BossBarsServerHost> BOSSBARSSERVERHOST = BossBarsServerHost.class;
    /** Host BossBarsBackend (lado: server). */
    public static final Class<BossBarsBackend> BOSSBARSBACKEND = BossBarsBackend.class;
    /** Host BossBarsBackendMut (lado: server). */
    public static final Class<BossBarsBackendMut> BOSSBARSBACKENDMUT = BossBarsBackendMut.class;
    /** Host ClientInputClientHost (lado: client). */
    public static final Class<ClientInputClientHost> CLIENTINPUTCLIENTHOST = ClientInputClientHost.class;
    /** Host ClientInputClientBackend (lado: client). */
    public static final Class<ClientInputClientBackend> CLIENTINPUTCLIENTBACKEND = ClientInputClientBackend.class;
    /** Host ClientInputClientBackendMut (lado: client). */
    public static final Class<ClientInputClientBackendMut> CLIENTINPUTCLIENTBACKENDMUT = ClientInputClientBackendMut.class;
    /** Host ClientNarratorClientHost (lado: client). */
    public static final Class<ClientNarratorClientHost> CLIENTNARRATORCLIENTHOST = ClientNarratorClientHost.class;
    /** Host ClientOptionsClientHost (lado: client). */
    public static final Class<ClientOptionsClientHost> CLIENTOPTIONSCLIENTHOST = ClientOptionsClientHost.class;
    /** Host ClientRenderClientHost (lado: client). */
    public static final Class<ClientRenderClientHost> CLIENTRENDERCLIENTHOST = ClientRenderClientHost.class;
    /** Host ClientRenderClientBackend (lado: server). */
    public static final Class<ClientRenderClientBackend> CLIENTRENDERCLIENTBACKEND = ClientRenderClientBackend.class;
    /** Host ClientTextClientHost (lado: client). */
    public static final Class<ClientTextClientHost> CLIENTTEXTCLIENTHOST = ClientTextClientHost.class;
    /** Host ClientViewClientHost (lado: client). */
    public static final Class<ClientViewClientHost> CLIENTVIEWCLIENTHOST = ClientViewClientHost.class;
    /** Host ConfigHost (lado: server). */
    public static final Class<ConfigHost> CONFIGHOST = ConfigHost.class;
    /** Host ConfigServerHost (lado: server). */
    public static final Class<ConfigServerHost> CONFIGSERVERHOST = ConfigServerHost.class;
    /** Host ConfigClientHost (lado: server). */
    public static final Class<ConfigClientHost> CONFIGCLIENTHOST = ConfigClientHost.class;
    /** Host ConfigurationTasksServerHost (lado: server). */
    public static final Class<ConfigurationTasksServerHost> CONFIGURATIONTASKSSERVERHOST = ConfigurationTasksServerHost.class;
    /** Host DataMapsBackend (lado: both). */
    public static final Class<DataMapsBackend> DATAMAPSBACKEND = DataMapsBackend.class;
    /** Host DatafixHost (lado: both). */
    public static final Class<DatafixHost> DATAFIXHOST = DatafixHost.class;
    /** Host DisplaysServerHost (lado: server). */
    public static final Class<DisplaysServerHost> DISPLAYSSERVERHOST = DisplaysServerHost.class;
    /** Host DisplaysBackend (lado: server). */
    public static final Class<DisplaysBackend> DISPLAYSBACKEND = DisplaysBackend.class;
    /** Host DisplaysBackendMut (lado: server). */
    public static final Class<DisplaysBackendMut> DISPLAYSBACKENDMUT = DisplaysBackendMut.class;
    /** Host DrawClientHost (lado: client). */
    public static final Class<DrawClientHost> DRAWCLIENTHOST = DrawClientHost.class;
    /** Host DrawContext (lado: server). */
    public static final Class<DrawContext> DRAWCONTEXT = DrawContext.class;
    /** Host BlockEntityDrawContext (lado: server). */
    public static final Class<BlockEntityDrawContext> BLOCKENTITYDRAWCONTEXT = BlockEntityDrawContext.class;
    /** Host CameraDrawContext (lado: server). */
    public static final Class<CameraDrawContext> CAMERADRAWCONTEXT = CameraDrawContext.class;
    /** Host WorldDrawContext (lado: server). */
    public static final Class<WorldDrawContext> WORLDDRAWCONTEXT = WorldDrawContext.class;
    /** Host PrepareRenderBuffersContext (lado: server). */
    public static final Class<PrepareRenderBuffersContext> PREPARERENDERBUFFERSCONTEXT = PrepareRenderBuffersContext.class;
    /** Host WorldPassDrawContext (lado: server). */
    public static final Class<WorldPassDrawContext> WORLDPASSDRAWCONTEXT = WorldPassDrawContext.class;
    /** Host WorldOitPassDrawContext (lado: server). */
    public static final Class<WorldOitPassDrawContext> WORLDOITPASSDRAWCONTEXT = WorldOitPassDrawContext.class;
    /** Host RenderLevelStageContext (lado: server). */
    public static final Class<RenderLevelStageContext> RENDERLEVELSTAGECONTEXT = RenderLevelStageContext.class;
    /** Host OffscreenDrawContext (lado: server). */
    public static final Class<OffscreenDrawContext> OFFSCREENDRAWCONTEXT = OffscreenDrawContext.class;
    /** Host FrameGraphContext (lado: server). */
    public static final Class<FrameGraphContext> FRAMEGRAPHCONTEXT = FrameGraphContext.class;
    /** Host EffectsClientHost (lado: server). */
    public static final Class<EffectsClientHost> EFFECTSCLIENTHOST = EffectsClientHost.class;
    /** Host EffectsClientBackend (lado: client). */
    public static final Class<EffectsClientBackend> EFFECTSCLIENTBACKEND = EffectsClientBackend.class;
    /** Host EntitiesHost (lado: both). */
    public static final Class<EntitiesHost> ENTITIESHOST = EntitiesHost.class;
    /** Host EntitiesServerHost (lado: server). */
    public static final Class<EntitiesServerHost> ENTITIESSERVERHOST = EntitiesServerHost.class;
    /** Host EntitiesBackendMut (lado: server). */
    public static final Class<EntitiesBackendMut> ENTITIESBACKENDMUT = EntitiesBackendMut.class;
    /** Host EntitiesClientBackendMut (lado: client). */
    public static final Class<EntitiesClientBackendMut> ENTITIESCLIENTBACKENDMUT = EntitiesClientBackendMut.class;
    /** Host EntityActionsBackendMut (lado: server). */
    public static final Class<EntityActionsBackendMut> ENTITYACTIONSBACKENDMUT = EntityActionsBackendMut.class;
    /** Host EntityAirFluidsBackend (lado: both). */
    public static final Class<EntityAirFluidsBackend> ENTITYAIRFLUIDSBACKEND = EntityAirFluidsBackend.class;
    /** Host EntityAirFluidsBackendMut (lado: server). */
    public static final Class<EntityAirFluidsBackendMut> ENTITYAIRFLUIDSBACKENDMUT = EntityAirFluidsBackendMut.class;
    /** Host EntityDamageBackend (lado: server). */
    public static final Class<EntityDamageBackend> ENTITYDAMAGEBACKEND = EntityDamageBackend.class;
    /** Host EntityDamageBackendMut (lado: server). */
    public static final Class<EntityDamageBackendMut> ENTITYDAMAGEBACKENDMUT = EntityDamageBackendMut.class;
    /** Host EntityDataBackend (lado: server). */
    public static final Class<EntityDataBackend> ENTITYDATABACKEND = EntityDataBackend.class;
    /** Host EntityDataClientBackend (lado: client). */
    public static final Class<EntityDataClientBackend> ENTITYDATACLIENTBACKEND = EntityDataClientBackend.class;
    /** Host EntityDataBackendMut (lado: server). */
    public static final Class<EntityDataBackendMut> ENTITYDATABACKENDMUT = EntityDataBackendMut.class;
    /** Host EntityFireFrostBackend (lado: both). */
    public static final Class<EntityFireFrostBackend> ENTITYFIREFROSTBACKEND = EntityFireFrostBackend.class;
    /** Host EntityFireFrostBackendMut (lado: server). */
    public static final Class<EntityFireFrostBackendMut> ENTITYFIREFROSTBACKENDMUT = EntityFireFrostBackendMut.class;
    /** Host EntityFireFrostClientBackendMut (lado: client). */
    public static final Class<EntityFireFrostClientBackendMut> ENTITYFIREFROSTCLIENTBACKENDMUT = EntityFireFrostClientBackendMut.class;
    /** Host EntityFlagsBackend (lado: server). */
    public static final Class<EntityFlagsBackend> ENTITYFLAGSBACKEND = EntityFlagsBackend.class;
    /** Host EntityFlagsBackendMut (lado: server). */
    public static final Class<EntityFlagsBackendMut> ENTITYFLAGSBACKENDMUT = EntityFlagsBackendMut.class;
    /** Host EntityIdentityBackend (lado: both). */
    public static final Class<EntityIdentityBackend> ENTITYIDENTITYBACKEND = EntityIdentityBackend.class;
    /** Host EntityIdentityBackendMut (lado: server). */
    public static final Class<EntityIdentityBackendMut> ENTITYIDENTITYBACKENDMUT = EntityIdentityBackendMut.class;
    /** Host EntityLeashBackend (lado: server). */
    public static final Class<EntityLeashBackend> ENTITYLEASHBACKEND = EntityLeashBackend.class;
    /** Host EntityLeashBackendMut (lado: server). */
    public static final Class<EntityLeashBackendMut> ENTITYLEASHBACKENDMUT = EntityLeashBackendMut.class;
    /** Host EntityLifetimeBackend (lado: server). */
    public static final Class<EntityLifetimeBackend> ENTITYLIFETIMEBACKEND = EntityLifetimeBackend.class;
    /** Host EntityLifetimeBackendMut (lado: server). */
    public static final Class<EntityLifetimeBackendMut> ENTITYLIFETIMEBACKENDMUT = EntityLifetimeBackendMut.class;
    /** Host EntityPhysicsBackend (lado: both). */
    public static final Class<EntityPhysicsBackend> ENTITYPHYSICSBACKEND = EntityPhysicsBackend.class;
    /** Host EntityPhysicsBackendMut (lado: server). */
    public static final Class<EntityPhysicsBackendMut> ENTITYPHYSICSBACKENDMUT = EntityPhysicsBackendMut.class;
    /** Host EntityPhysicsClientBackendMut (lado: client). */
    public static final Class<EntityPhysicsClientBackendMut> ENTITYPHYSICSCLIENTBACKENDMUT = EntityPhysicsClientBackendMut.class;
    /** Host EntityPositionBackend (lado: both). */
    public static final Class<EntityPositionBackend> ENTITYPOSITIONBACKEND = EntityPositionBackend.class;
    /** Host EntityPositionBackendMut (lado: server). */
    public static final Class<EntityPositionBackendMut> ENTITYPOSITIONBACKENDMUT = EntityPositionBackendMut.class;
    /** Host EntityPositionClientBackendMut (lado: client). */
    public static final Class<EntityPositionClientBackendMut> ENTITYPOSITIONCLIENTBACKENDMUT = EntityPositionClientBackendMut.class;
    /** Host EntityRidingBackend (lado: both). */
    public static final Class<EntityRidingBackend> ENTITYRIDINGBACKEND = EntityRidingBackend.class;
    /** Host EntitySightBackend (lado: both). */
    public static final Class<EntitySightBackend> ENTITYSIGHTBACKEND = EntitySightBackend.class;
    /** Host EntityStanceBackend (lado: both). */
    public static final Class<EntityStanceBackend> ENTITYSTANCEBACKEND = EntityStanceBackend.class;
    /** Host EntityStanceBackendMut (lado: server). */
    public static final Class<EntityStanceBackendMut> ENTITYSTANCEBACKENDMUT = EntityStanceBackendMut.class;
    /** Host FluidsHost (lado: both). */
    public static final Class<FluidsHost> FLUIDSHOST = FluidsHost.class;
    /** Host FluidsServerHost (lado: server). */
    public static final Class<FluidsServerHost> FLUIDSSERVERHOST = FluidsServerHost.class;
    /** Host FluidsEnergyBackend (lado: server). */
    public static final Class<FluidsEnergyBackend> FLUIDSENERGYBACKEND = FluidsEnergyBackend.class;
    /** Host FluidsEnergyBackendMut (lado: server). */
    public static final Class<FluidsEnergyBackendMut> FLUIDSENERGYBACKENDMUT = FluidsEnergyBackendMut.class;
    /** Host ItemEntitiesHost (lado: both). */
    public static final Class<ItemEntitiesHost> ITEMENTITIESHOST = ItemEntitiesHost.class;
    /** Host ItemEntitiesBackend (lado: server). */
    public static final Class<ItemEntitiesBackend> ITEMENTITIESBACKEND = ItemEntitiesBackend.class;
    /** Host ItemEntitiesBackendMut (lado: server). */
    public static final Class<ItemEntitiesBackendMut> ITEMENTITIESBACKENDMUT = ItemEntitiesBackendMut.class;
    /** Host ItemParticlesClientHost (lado: server). */
    public static final Class<ItemParticlesClientHost> ITEMPARTICLESCLIENTHOST = ItemParticlesClientHost.class;
    /** Host ItemsHost (lado: both). */
    public static final Class<ItemsHost> ITEMSHOST = ItemsHost.class;
    /** Host ItemsClientHost (lado: client). */
    public static final Class<ItemsClientHost> ITEMSCLIENTHOST = ItemsClientHost.class;
    /** Host ItemsBackend (lado: both). */
    public static final Class<ItemsBackend> ITEMSBACKEND = ItemsBackend.class;
    /** Host ItemsBackendMut (lado: server). */
    public static final Class<ItemsBackendMut> ITEMSBACKENDMUT = ItemsBackendMut.class;
    /** Host KeysHost (lado: both). */
    public static final Class<KeysHost> KEYSHOST = KeysHost.class;
    /** Host KeysBackend (lado: both). */
    public static final Class<KeysBackend> KEYSBACKEND = KeysBackend.class;
    /** Host LevelBlockUpdatesBackend (lado: server). */
    public static final Class<LevelBlockUpdatesBackend> LEVELBLOCKUPDATESBACKEND = LevelBlockUpdatesBackend.class;
    /** Host LevelBlockUpdatesBackendMut (lado: server). */
    public static final Class<LevelBlockUpdatesBackendMut> LEVELBLOCKUPDATESBACKENDMUT = LevelBlockUpdatesBackendMut.class;
    /** Host LevelBlocksBackend (lado: server). */
    public static final Class<LevelBlocksBackend> LEVELBLOCKSBACKEND = LevelBlocksBackend.class;
    /** Host LevelBlocksBackendMut (lado: server). */
    public static final Class<LevelBlocksBackendMut> LEVELBLOCKSBACKENDMUT = LevelBlocksBackendMut.class;
    /** Host LevelChunksBackend (lado: server). */
    public static final Class<LevelChunksBackend> LEVELCHUNKSBACKEND = LevelChunksBackend.class;
    /** Host LevelChunksBackendMut (lado: server). */
    public static final Class<LevelChunksBackendMut> LEVELCHUNKSBACKENDMUT = LevelChunksBackendMut.class;
    /** Host LevelCollisionBackend (lado: both). */
    public static final Class<LevelCollisionBackend> LEVELCOLLISIONBACKEND = LevelCollisionBackend.class;
    /** Host LevelDatapacksBackend (lado: both). */
    public static final Class<LevelDatapacksBackend> LEVELDATAPACKSBACKEND = LevelDatapacksBackend.class;
    /** Host LevelDatapacksBackendMut (lado: server). */
    public static final Class<LevelDatapacksBackendMut> LEVELDATAPACKSBACKENDMUT = LevelDatapacksBackendMut.class;
    /** Host LevelDimensionBackend (lado: both). */
    public static final Class<LevelDimensionBackend> LEVELDIMENSIONBACKEND = LevelDimensionBackend.class;
    /** Host LevelDimensionBackendMut (lado: server). */
    public static final Class<LevelDimensionBackendMut> LEVELDIMENSIONBACKENDMUT = LevelDimensionBackendMut.class;
    /** Host LevelDragonFightBackend (lado: server). */
    public static final Class<LevelDragonFightBackend> LEVELDRAGONFIGHTBACKEND = LevelDragonFightBackend.class;
    /** Host LevelDragonFightBackendMut (lado: server). */
    public static final Class<LevelDragonFightBackendMut> LEVELDRAGONFIGHTBACKENDMUT = LevelDragonFightBackendMut.class;
    /** Host LevelEffectsBackendMut (lado: server). */
    public static final Class<LevelEffectsBackendMut> LEVELEFFECTSBACKENDMUT = LevelEffectsBackendMut.class;
    /** Host LevelEffectsClientBackendMut (lado: client). */
    public static final Class<LevelEffectsClientBackendMut> LEVELEFFECTSCLIENTBACKENDMUT = LevelEffectsClientBackendMut.class;
    /** Host LevelEntitiesBackend (lado: server). */
    public static final Class<LevelEntitiesBackend> LEVELENTITIESBACKEND = LevelEntitiesBackend.class;
    /** Host LevelEntitiesBackendMut (lado: server). */
    public static final Class<LevelEntitiesBackendMut> LEVELENTITIESBACKENDMUT = LevelEntitiesBackendMut.class;
    /** Host LevelFluidsBackend (lado: both). */
    public static final Class<LevelFluidsBackend> LEVELFLUIDSBACKEND = LevelFluidsBackend.class;
    /** Host LevelFluidsBackendMut (lado: server). */
    public static final Class<LevelFluidsBackendMut> LEVELFLUIDSBACKENDMUT = LevelFluidsBackendMut.class;
    /** Host LevelLightBackend (lado: both). */
    public static final Class<LevelLightBackend> LEVELLIGHTBACKEND = LevelLightBackend.class;
    /** Host LevelLightBackendMut (lado: server). */
    public static final Class<LevelLightBackendMut> LEVELLIGHTBACKENDMUT = LevelLightBackendMut.class;
    /** Host LevelLightClientBackendMut (lado: client). */
    public static final Class<LevelLightClientBackendMut> LEVELLIGHTCLIENTBACKENDMUT = LevelLightClientBackendMut.class;
    /** Host LevelRulesBackend (lado: server). */
    public static final Class<LevelRulesBackend> LEVELRULESBACKEND = LevelRulesBackend.class;
    /** Host LevelRulesBackendMut (lado: server). */
    public static final Class<LevelRulesBackendMut> LEVELRULESBACKENDMUT = LevelRulesBackendMut.class;
    /** Host LevelSavedDataBackend (lado: server). */
    public static final Class<LevelSavedDataBackend> LEVELSAVEDDATABACKEND = LevelSavedDataBackend.class;
    /** Host LevelSavedDataBackendMut (lado: server). */
    public static final Class<LevelSavedDataBackendMut> LEVELSAVEDDATABACKENDMUT = LevelSavedDataBackendMut.class;
    /** Host LevelSignalsBackend (lado: server). */
    public static final Class<LevelSignalsBackend> LEVELSIGNALSBACKEND = LevelSignalsBackend.class;
    /** Host LevelSpawningBackend (lado: server). */
    public static final Class<LevelSpawningBackend> LEVELSPAWNINGBACKEND = LevelSpawningBackend.class;
    /** Host LevelSpawningBackendMut (lado: server). */
    public static final Class<LevelSpawningBackendMut> LEVELSPAWNINGBACKENDMUT = LevelSpawningBackendMut.class;
    /** Host LevelTicketsBackend (lado: server). */
    public static final Class<LevelTicketsBackend> LEVELTICKETSBACKEND = LevelTicketsBackend.class;
    /** Host LevelTicketsBackendMut (lado: server). */
    public static final Class<LevelTicketsBackendMut> LEVELTICKETSBACKENDMUT = LevelTicketsBackendMut.class;
    /** Host LevelTickingBackend (lado: server). */
    public static final Class<LevelTickingBackend> LEVELTICKINGBACKEND = LevelTickingBackend.class;
    /** Host LevelTickingBackendMut (lado: server). */
    public static final Class<LevelTickingBackendMut> LEVELTICKINGBACKENDMUT = LevelTickingBackendMut.class;
    /** Host LevelTickingClientBackendMut (lado: client). */
    public static final Class<LevelTickingClientBackendMut> LEVELTICKINGCLIENTBACKENDMUT = LevelTickingClientBackendMut.class;
    /** Host LevelTimeBackend (lado: client). */
    public static final Class<LevelTimeBackend> LEVELTIMEBACKEND = LevelTimeBackend.class;
    /** Host LevelTimeBackendMut (lado: server). */
    public static final Class<LevelTimeBackendMut> LEVELTIMEBACKENDMUT = LevelTimeBackendMut.class;
    /** Host LevelWeatherBackend (lado: both). */
    public static final Class<LevelWeatherBackend> LEVELWEATHERBACKEND = LevelWeatherBackend.class;
    /** Host LevelWeatherBackendMut (lado: server). */
    public static final Class<LevelWeatherBackendMut> LEVELWEATHERBACKENDMUT = LevelWeatherBackendMut.class;
    /** Host LevelWorldBorderBackend (lado: server). */
    public static final Class<LevelWorldBorderBackend> LEVELWORLDBORDERBACKEND = LevelWorldBorderBackend.class;
    /** Host LevelWorldgenBackend (lado: server). */
    public static final Class<LevelWorldgenBackend> LEVELWORLDGENBACKEND = LevelWorldgenBackend.class;
    /** Host LevelWorldgenBackendMut (lado: server). */
    public static final Class<LevelWorldgenBackendMut> LEVELWORLDGENBACKENDMUT = LevelWorldgenBackendMut.class;
    /** Host LevelsHost (lado: both). */
    public static final Class<LevelsHost> LEVELSHOST = LevelsHost.class;
    /** Host LevelsClientBackendMut (lado: client). */
    public static final Class<LevelsClientBackendMut> LEVELSCLIENTBACKENDMUT = LevelsClientBackendMut.class;
    /** Host LivingHost (lado: both). */
    public static final Class<LivingHost> LIVINGHOST = LivingHost.class;
    /** Host LivingBackend (lado: both). */
    public static final Class<LivingBackend> LIVINGBACKEND = LivingBackend.class;
    /** Host LivingClientBackend (lado: client). */
    public static final Class<LivingClientBackend> LIVINGCLIENTBACKEND = LivingClientBackend.class;
    /** Host LivingBackendMut (lado: server). */
    public static final Class<LivingBackendMut> LIVINGBACKENDMUT = LivingBackendMut.class;
    /** Host MathHost (lado: both). */
    public static final Class<MathHost> MATHHOST = MathHost.class;
    /** Host MenusClientHost (lado: client). */
    public static final Class<MenusClientHost> MENUSCLIENTHOST = MenusClientHost.class;
    /** Host MenusBackend (lado: server). */
    public static final Class<MenusBackend> MENUSBACKEND = MenusBackend.class;
    /** Host MenusClientBackend (lado: client). */
    public static final Class<MenusClientBackend> MENUSCLIENTBACKEND = MenusClientBackend.class;
    /** Host MenusClientBackendMut (lado: client). */
    public static final Class<MenusClientBackendMut> MENUSCLIENTBACKENDMUT = MenusClientBackendMut.class;
    /** Host MenusBackendMut (lado: server). */
    public static final Class<MenusBackendMut> MENUSBACKENDMUT = MenusBackendMut.class;
    /** Host MerchantsServerHost (lado: server). */
    public static final Class<MerchantsServerHost> MERCHANTSSERVERHOST = MerchantsServerHost.class;
    /** Host MerchantsBackend (lado: server). */
    public static final Class<MerchantsBackend> MERCHANTSBACKEND = MerchantsBackend.class;
    /** Host MerchantsBackendMut (lado: server). */
    public static final Class<MerchantsBackendMut> MERCHANTSBACKENDMUT = MerchantsBackendMut.class;
    /** Host MinecartsServerHost (lado: server). */
    public static final Class<MinecartsServerHost> MINECARTSSERVERHOST = MinecartsServerHost.class;
    /** Host MinecartsBackend (lado: server). */
    public static final Class<MinecartsBackend> MINECARTSBACKEND = MinecartsBackend.class;
    /** Host MinecartsBackendMut (lado: server). */
    public static final Class<MinecartsBackendMut> MINECARTSBACKENDMUT = MinecartsBackendMut.class;
    /** Host MobsHost (lado: both). */
    public static final Class<MobsHost> MOBSHOST = MobsHost.class;
    /** Host MobsServerHost (lado: server). */
    public static final Class<MobsServerHost> MOBSSERVERHOST = MobsServerHost.class;
    /** Host MobsBackend (lado: server). */
    public static final Class<MobsBackend> MOBSBACKEND = MobsBackend.class;
    /** Host MobsBackendMut (lado: server). */
    public static final Class<MobsBackendMut> MOBSBACKENDMUT = MobsBackendMut.class;
    /** Host ModStateHost (lado: both). */
    public static final Class<ModStateHost> MODSTATEHOST = ModStateHost.class;
    /** Host ModStateServerHost (lado: server). */
    public static final Class<ModStateServerHost> MODSTATESERVERHOST = ModStateServerHost.class;
    /** Host NetworkClientHost (lado: client). */
    public static final Class<NetworkClientHost> NETWORKCLIENTHOST = NetworkClientHost.class;
    /** Host PayloadDropsHost (lado: both). */
    public static final Class<PayloadDropsHost> PAYLOADDROPSHOST = PayloadDropsHost.class;
    /** Host PayloadTokensHost (lado: both). */
    public static final Class<PayloadTokensHost> PAYLOADTOKENSHOST = PayloadTokensHost.class;
    /** Host PayloadsBackendMut (lado: server). */
    public static final Class<PayloadsBackendMut> PAYLOADSBACKENDMUT = PayloadsBackendMut.class;
    /** Host PayloadsServerHost (lado: server). */
    public static final Class<PayloadsServerHost> PAYLOADSSERVERHOST = PayloadsServerHost.class;
    /** Host PayloadsClientHost (lado: client). */
    public static final Class<PayloadsClientHost> PAYLOADSCLIENTHOST = PayloadsClientHost.class;
    /** Host PlayerCooldownsBackend (lado: server). */
    public static final Class<PlayerCooldownsBackend> PLAYERCOOLDOWNSBACKEND = PlayerCooldownsBackend.class;
    /** Host PlayerCooldownsBackendMut (lado: server). */
    public static final Class<PlayerCooldownsBackendMut> PLAYERCOOLDOWNSBACKENDMUT = PlayerCooldownsBackendMut.class;
    /** Host PlayerExperienceBackend (lado: server). */
    public static final Class<PlayerExperienceBackend> PLAYEREXPERIENCEBACKEND = PlayerExperienceBackend.class;
    /** Host PlayerExperienceBackendMut (lado: server). */
    public static final Class<PlayerExperienceBackendMut> PLAYEREXPERIENCEBACKENDMUT = PlayerExperienceBackendMut.class;
    /** Host PlayerFakesBackend (lado: server). */
    public static final Class<PlayerFakesBackend> PLAYERFAKESBACKEND = PlayerFakesBackend.class;
    /** Host PlayerFakesBackendMut (lado: server). */
    public static final Class<PlayerFakesBackendMut> PLAYERFAKESBACKENDMUT = PlayerFakesBackendMut.class;
    /** Host PlayerFoodBackend (lado: both). */
    public static final Class<PlayerFoodBackend> PLAYERFOODBACKEND = PlayerFoodBackend.class;
    /** Host PlayerFoodBackendMut (lado: server). */
    public static final Class<PlayerFoodBackendMut> PLAYERFOODBACKENDMUT = PlayerFoodBackendMut.class;
    /** Host PlayerInteractionBackend (lado: both). */
    public static final Class<PlayerInteractionBackend> PLAYERINTERACTIONBACKEND = PlayerInteractionBackend.class;
    /** Host PlayerInteractionBackendMut (lado: server). */
    public static final Class<PlayerInteractionBackendMut> PLAYERINTERACTIONBACKENDMUT = PlayerInteractionBackendMut.class;
    /** Host PlayerInventoryBackend (lado: both). */
    public static final Class<PlayerInventoryBackend> PLAYERINVENTORYBACKEND = PlayerInventoryBackend.class;
    /** Host PlayerInventoryBackendMut (lado: server). */
    public static final Class<PlayerInventoryBackendMut> PLAYERINVENTORYBACKENDMUT = PlayerInventoryBackendMut.class;
    /** Host PlayerMenusBackend (lado: both). */
    public static final Class<PlayerMenusBackend> PLAYERMENUSBACKEND = PlayerMenusBackend.class;
    /** Host PlayerMenusBackendMut (lado: server). */
    public static final Class<PlayerMenusBackendMut> PLAYERMENUSBACKENDMUT = PlayerMenusBackendMut.class;
    /** Host PlayerMenusClientBackendMut (lado: client). */
    public static final Class<PlayerMenusClientBackendMut> PLAYERMENUSCLIENTBACKENDMUT = PlayerMenusClientBackendMut.class;
    /** Host PlayerMessagesBackendMut (lado: server). */
    public static final Class<PlayerMessagesBackendMut> PLAYERMESSAGESBACKENDMUT = PlayerMessagesBackendMut.class;
    /** Host PlayerModesBackend (lado: server). */
    public static final Class<PlayerModesBackend> PLAYERMODESBACKEND = PlayerModesBackend.class;
    /** Host PlayerModesBackendMut (lado: server). */
    public static final Class<PlayerModesBackendMut> PLAYERMODESBACKENDMUT = PlayerModesBackendMut.class;
    /** Host PlayerProgressBackend (lado: server). */
    public static final Class<PlayerProgressBackend> PLAYERPROGRESSBACKEND = PlayerProgressBackend.class;
    /** Host PlayerProgressBackendMut (lado: server). */
    public static final Class<PlayerProgressBackendMut> PLAYERPROGRESSBACKENDMUT = PlayerProgressBackendMut.class;
    /** Host PlayerRecipesBackend (lado: server). */
    public static final Class<PlayerRecipesBackend> PLAYERRECIPESBACKEND = PlayerRecipesBackend.class;
    /** Host PlayerRecipesBackendMut (lado: server). */
    public static final Class<PlayerRecipesBackendMut> PLAYERRECIPESBACKENDMUT = PlayerRecipesBackendMut.class;
    /** Host PlayerSessionBackend (lado: server). */
    public static final Class<PlayerSessionBackend> PLAYERSESSIONBACKEND = PlayerSessionBackend.class;
    /** Host PlayerSleepBackend (lado: server). */
    public static final Class<PlayerSleepBackend> PLAYERSLEEPBACKEND = PlayerSleepBackend.class;
    /** Host PlayerSleepBackendMut (lado: server). */
    public static final Class<PlayerSleepBackendMut> PLAYERSLEEPBACKENDMUT = PlayerSleepBackendMut.class;
    /** Host PlayerWorldBackend (lado: both). */
    public static final Class<PlayerWorldBackend> PLAYERWORLDBACKEND = PlayerWorldBackend.class;
    /** Host PlayerWorldBackendMut (lado: server). */
    public static final Class<PlayerWorldBackendMut> PLAYERWORLDBACKENDMUT = PlayerWorldBackendMut.class;
    /** Host PlayerWorldClientBackendMut (lado: client). */
    public static final Class<PlayerWorldClientBackendMut> PLAYERWORLDCLIENTBACKENDMUT = PlayerWorldClientBackendMut.class;
    /** Host PlayersHost (lado: both). */
    public static final Class<PlayersHost> PLAYERSHOST = PlayersHost.class;
    /** Host PlayersServerHost (lado: server). */
    public static final Class<PlayersServerHost> PLAYERSSERVERHOST = PlayersServerHost.class;
    /** Host PlayersClientHost (lado: client). */
    public static final Class<PlayersClientHost> PLAYERSCLIENTHOST = PlayersClientHost.class;
    /** Host PlayersClientBackend (lado: client). */
    public static final Class<PlayersClientBackend> PLAYERSCLIENTBACKEND = PlayersClientBackend.class;
    /** Host PlayersClientBackendMut (lado: client). */
    public static final Class<PlayersClientBackendMut> PLAYERSCLIENTBACKENDMUT = PlayersClientBackendMut.class;
    /** Host ProjectilesServerHost (lado: server). */
    public static final Class<ProjectilesServerHost> PROJECTILESSERVERHOST = ProjectilesServerHost.class;
    /** Host ProjectilesBackend (lado: server). */
    public static final Class<ProjectilesBackend> PROJECTILESBACKEND = ProjectilesBackend.class;
    /** Host ProjectilesBackendMut (lado: server). */
    public static final Class<ProjectilesBackendMut> PROJECTILESBACKENDMUT = ProjectilesBackendMut.class;
    /** Host RaidsBackend (lado: server). */
    public static final Class<RaidsBackend> RAIDSBACKEND = RaidsBackend.class;
    /** Host RaidsBackendMut (lado: server). */
    public static final Class<RaidsBackendMut> RAIDSBACKENDMUT = RaidsBackendMut.class;
    /** Host RecipePropertiesHost (lado: both). */
    public static final Class<RecipePropertiesHost> RECIPEPROPERTIESHOST = RecipePropertiesHost.class;
    /** Host RecipesHost (lado: both). */
    public static final Class<RecipesHost> RECIPESHOST = RecipesHost.class;
    /** Host RecipesClientHost (lado: client). */
    public static final Class<RecipesClientHost> RECIPESCLIENTHOST = RecipesClientHost.class;
    /** Host RecipesBackend (lado: both). */
    public static final Class<RecipesBackend> RECIPESBACKEND = RecipesBackend.class;
    /** Host ResourcesHost (lado: both). */
    public static final Class<ResourcesHost> RESOURCESHOST = ResourcesHost.class;
    /** Host ScoreboardServerHost (lado: server). */
    public static final Class<ScoreboardServerHost> SCOREBOARDSERVERHOST = ScoreboardServerHost.class;
    /** Host ScoreboardBackend (lado: server). */
    public static final Class<ScoreboardBackend> SCOREBOARDBACKEND = ScoreboardBackend.class;
    /** Host ScoreboardBackendMut (lado: server). */
    public static final Class<ScoreboardBackendMut> SCOREBOARDBACKENDMUT = ScoreboardBackendMut.class;
    /** Host ScoreboardClientHost (lado: client). */
    public static final Class<ScoreboardClientHost> SCOREBOARDCLIENTHOST = ScoreboardClientHost.class;
    /** Host ScreensClientHost (lado: server). */
    public static final Class<ScreensClientHost> SCREENSCLIENTHOST = ScreensClientHost.class;
    /** Host ServicesServerHost (lado: server). */
    public static final Class<ServicesServerHost> SERVICESSERVERHOST = ServicesServerHost.class;
    /** Host ServicesClientHost (lado: server). */
    public static final Class<ServicesClientHost> SERVICESCLIENTHOST = ServicesClientHost.class;
    /** Host ClientSession (lado: client). */
    public static final Class<ClientSession> CLIENTSESSION = ClientSession.class;
    /** Host Commands (lado: server). */
    public static final Class<Commands> COMMANDS = Commands.class;
    /** Host Levels (lado: server). */
    public static final Class<Levels> LEVELS = Levels.class;
    /** Host Messages (lado: server). */
    public static final Class<Messages> MESSAGES = Messages.class;
    /** Host Players (lado: server). */
    public static final Class<Players> PLAYERS = Players.class;
    /** Host Profiles (lado: server). */
    public static final Class<Profiles> PROFILES = Profiles.class;
    /** Host RuntimeLevels (lado: server). */
    public static final Class<RuntimeLevels> RUNTIMELEVELS = RuntimeLevels.class;
    /** Host RenderAssets (lado: client). */
    public static final Class<RenderAssets> RENDERASSETS = RenderAssets.class;
    /** Host InstanceGroups (lado: server). */
    public static final Class<InstanceGroups> INSTANCEGROUPS = InstanceGroups.class;
    /** Host TagsHost (lado: server). */
    public static final Class<TagsHost> TAGSHOST = TagsHost.class;
    /** Host TextHost (lado: both). */
    public static final Class<TextHost> TEXTHOST = TextHost.class;
    /** Host WorldEditBackendMut (lado: server). */
    public static final Class<WorldEditBackendMut> WORLDEDITBACKENDMUT = WorldEditBackendMut.class;

    /** Registra todos os hosts conhecidos no DustApi. */
    public static void registerAll(DustApi api) {
        // api.registerHost(ADVANCEMENTSSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(AUDIOCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(BLOCKENTITIESHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(BLOCKENTITIESBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(BLOCKENTITIESBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(BLOCKSTATESHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(BLOCKSTATESBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(BOSSBARSSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(BOSSBARSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(BOSSBARSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CLIENTINPUTCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CLIENTINPUTCLIENTBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CLIENTINPUTCLIENTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CLIENTNARRATORCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CLIENTOPTIONSCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CLIENTRENDERCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CLIENTRENDERCLIENTBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CLIENTTEXTCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CLIENTVIEWCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CONFIGHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CONFIGSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CONFIGCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CONFIGURATIONTASKSSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(DATAMAPSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(DATAFIXHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(DISPLAYSSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(DISPLAYSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(DISPLAYSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(DRAWCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(DRAWCONTEXT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(BLOCKENTITYDRAWCONTEXT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CAMERADRAWCONTEXT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(WORLDDRAWCONTEXT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PREPARERENDERBUFFERSCONTEXT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(WORLDPASSDRAWCONTEXT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(WORLDOITPASSDRAWCONTEXT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(RENDERLEVELSTAGECONTEXT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(OFFSCREENDRAWCONTEXT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(FRAMEGRAPHCONTEXT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(EFFECTSCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(EFFECTSCLIENTBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITIESHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITIESSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITIESBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITIESCLIENTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYACTIONSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYAIRFLUIDSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYAIRFLUIDSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYDAMAGEBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYDAMAGEBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYDATABACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYDATACLIENTBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYDATABACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYFIREFROSTBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYFIREFROSTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYFIREFROSTCLIENTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYFLAGSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYFLAGSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYIDENTITYBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYIDENTITYBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYLEASHBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYLEASHBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYLIFETIMEBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYLIFETIMEBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYPHYSICSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYPHYSICSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYPHYSICSCLIENTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYPOSITIONBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYPOSITIONBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYPOSITIONCLIENTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYRIDINGBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYSIGHTBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYSTANCEBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ENTITYSTANCEBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(FLUIDSHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(FLUIDSSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(FLUIDSENERGYBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(FLUIDSENERGYBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ITEMENTITIESHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ITEMENTITIESBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ITEMENTITIESBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ITEMPARTICLESCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ITEMSHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ITEMSCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ITEMSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(ITEMSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(KEYSHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(KEYSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELBLOCKUPDATESBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELBLOCKUPDATESBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELBLOCKSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELBLOCKSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELCHUNKSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELCHUNKSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELCOLLISIONBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELDATAPACKSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELDATAPACKSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELDIMENSIONBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELDIMENSIONBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELDRAGONFIGHTBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELDRAGONFIGHTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELEFFECTSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELEFFECTSCLIENTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELENTITIESBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELENTITIESBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELFLUIDSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELFLUIDSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELLIGHTBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELLIGHTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELLIGHTCLIENTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELRULESBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELRULESBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELSAVEDDATABACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELSAVEDDATABACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELSIGNALSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELSPAWNINGBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELSPAWNINGBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELTICKETSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELTICKETSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELTICKINGBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELTICKINGBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELTICKINGCLIENTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELTIMEBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELTIMEBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELWEATHERBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELWEATHERBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELWORLDBORDERBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELWORLDGENBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELWORLDGENBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELSHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELSCLIENTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LIVINGHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LIVINGBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LIVINGCLIENTBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LIVINGBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MATHHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MENUSCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MENUSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MENUSCLIENTBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MENUSCLIENTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MENUSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MERCHANTSSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MERCHANTSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MERCHANTSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MINECARTSSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MINECARTSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MINECARTSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MOBSHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MOBSSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MOBSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MOBSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MODSTATEHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MODSTATESERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(NETWORKCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PAYLOADDROPSHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PAYLOADTOKENSHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PAYLOADSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PAYLOADSSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PAYLOADSCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERCOOLDOWNSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERCOOLDOWNSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYEREXPERIENCEBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYEREXPERIENCEBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERFAKESBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERFAKESBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERFOODBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERFOODBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERINTERACTIONBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERINTERACTIONBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERINVENTORYBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERINVENTORYBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERMENUSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERMENUSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERMENUSCLIENTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERMESSAGESBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERMODESBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERMODESBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERPROGRESSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERPROGRESSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERRECIPESBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERRECIPESBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERSESSIONBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERSLEEPBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERSLEEPBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERWORLDBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERWORLDBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERWORLDCLIENTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERSHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERSSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERSCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERSCLIENTBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERSCLIENTBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PROJECTILESSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PROJECTILESBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PROJECTILESBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(RAIDSBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(RAIDSBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(RECIPEPROPERTIESHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(RECIPESHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(RECIPESCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(RECIPESBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(RESOURCESHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(SCOREBOARDSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(SCOREBOARDBACKEND.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(SCOREBOARDBACKENDMUT.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(SCOREBOARDCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(SCREENSCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(SERVICESSERVERHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(SERVICESCLIENTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(CLIENTSESSION.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(COMMANDS.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(LEVELS.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(MESSAGES.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PLAYERS.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(PROFILES.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(RUNTIMELEVELS.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(RENDERASSETS.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(INSTANCEGROUPS.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(TAGSHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(TEXTHOST.class, ...);  // preencha com a instancia do jogo
        // api.registerHost(WORLDEDITBACKENDMUT.class, ...);  // preencha com a instancia do jogo
    }
}