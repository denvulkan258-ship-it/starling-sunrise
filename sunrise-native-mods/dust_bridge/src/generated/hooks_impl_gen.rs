// Auto-generated Hooks methods (listen / collect / cancel)
    fn add(&self, _origin: [i32; 3], _context: &mut dyn SectionGeometryContext) { if origin != [0, 64, 0] { return; } let light = [context.level().brightness(LightLayer::Sky, [8, 65, 8]) as u8, 0]; context.add("minecraft:block/gold_block", SectionQuad { positions: [[7.0, 1.01, 7.0], [7.0, 1.01, 9.0], [9.0, 1.01, 9.0], [9.0, 1.01, 7.0]], _uvs: [[0.0, 0.0], [0.0, 1.0], [1.0, 1.0], [1.0, 0.0]], _color: 0xFFFF_FFFF, light, _translucent: false, }) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("add");
    }

    fn add_client_reload_listeners(&self, _context: &dyn ClientReloadListenerContext, _event: &mut AddClientReloadListenersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("add_client_reload_listeners");
    }

    fn add_pack_finders(&self, _context: &mut dyn PackDiscoveryContext, _event: &mut AddPackFindersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("add_pack_finders");
    }

    fn add_section_geometry(&self, _context: &RegistrationContext, _event: &mut AddSectionGeometryEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("add_section_geometry");
    }

    fn add_server_reload_listeners(&self, _context: &dyn ReloadContext, _event: &mut AddServerReloadListenersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("add_server_reload_listeners");
    }

    fn alter_ground(&self, _context: &dyn WorldgenHost, _event: &mut AlterGroundEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("alter_ground");
    }

    fn anvil_update(&self, _host: HostSide, _event: &mut AnvilUpdateEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("anvil_update") { Flow::Continue } else { Flow::Cancel }
    }

    fn armor_hurt(&self, _host: &mut dyn ServerHost, _event: &mut ArmorHurtEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("armor_hurt") { Flow::Continue } else { Flow::Cancel }
    }

    fn armor_stand_manipulate(&self, _host: &mut dyn ServerHost, _event: &mut ArmorStandManipulateEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("armor_stand_manipulate") { Flow::Continue } else { Flow::Cancel }
    }

    fn arrow_loose(&self, _host: &mut dyn ServerHost, _event: &mut ArrowLooseEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("arrow_loose") { Flow::Continue } else { Flow::Cancel }
    }

    fn arrow_nock(&self, _host: &mut dyn ServerHost, _event: &mut ArrowNockEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("arrow_nock") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_break_progress_update(&self, _host: &mut dyn ServerHost, _event: &mut BlockBreakProgressUpdateEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("block_break_progress_update");
    }

    fn block_changed(&self, _level: &dyn LevelHost, _event: &mut BlockChangedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("block_changed");
    }

    fn block_clone_item() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("block_clone_item");
    }

    fn block_cook(&self, _host: &mut dyn ServerHost, _event: &mut BlockCookEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("block_cook");
    }

    fn block_damage_abort(&self, _host: &mut dyn ServerHost, _event: &mut BlockDamageAbortEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("block_damage_abort");
    }

    fn block_dispense_armor(&self, _host: &mut dyn ServerHost, _event: &mut BlockDispenseArmorEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("block_dispense_armor");
    }

    fn block_entity_draw_context() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("block_entity_draw_context");
    }

    fn block_entity_type_add_blocks(&self, _context: &RegistrationContext, _event: &mut BlockEntityTypeAddBlocksEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("block_entity_type_add_blocks");
    }

    fn block_extra_models() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("block_extra_models");
    }

    fn block_fade(&self, _level: &dyn LevelHost, _event: &mut BlockFadeEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("block_fade") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_failed_dispense(&self, _host: &mut dyn ServerHost, _event: &mut BlockFailedDispenseEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("block_failed_dispense");
    }

    fn block_form(&self, _level: &dyn LevelHost, _event: &mut BlockFormEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("block_form") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_grow_feature(&self, _level: &mut dyn LevelRandomHost, _event: &mut BlockGrowFeatureEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("block_grow_feature") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_highlight(&self, _host: &dyn ClientHost, _event: &mut BlockHighlightEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("block_highlight") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_ignite(&self, _level: &dyn LevelHost, _event: &mut BlockIgniteEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("block_ignite") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_interaction_range(&self, _context: &dyn LoopContext, _event: &mut BlockInteractionRangeEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("block_interaction_range");
    }

    fn block_lock_check(&self, _host: &mut dyn ServerHost, _event: &mut BlockLockCheckEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("block_lock_check") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_receive_game(&self, _host: &mut dyn ServerHost, _event_: &mut BlockReceiveGameEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("block_receive_game") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_shear_entity(&self, _host: &mut dyn ServerHost, _event: &mut BlockShearEntityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("block_shear_entity");
    }

    fn block_spread(&self, _level: &dyn LevelHost, _event: &mut BlockSpreadEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("block_spread") { Flow::Continue } else { Flow::Cancel }
    }

    fn block_tool_modification(&self, _host: &dyn Host, _event: &mut BlockToolModificationEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("block_tool_modification") { Flow::Continue } else { Flow::Cancel }
    }

    fn blocks(&self, _context: &RegistrationContext, _event: &mut BlocksEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("blocks");
    }

    fn bonemeal(&self, _host: HostSide, _event: &mut BonemealEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("bonemeal") { Flow::Continue } else { Flow::Cancel }
    }

    fn boss_bar() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("boss_bar");
    }

    fn break_block(&self, _host: &mut dyn ServerHost, _event: &mut BreakBlockEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("break_block") { Flow::Continue } else { Flow::Cancel }
    }

    fn broadcast_message(&self, _host: &dyn Host, _event: &mut BroadcastMessageEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("broadcast_message") { Flow::Continue } else { Flow::Cancel }
    }

    fn bucket_empty(&self, _host: &mut dyn ServerHost, _event: &mut BucketEmptyEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("bucket_empty") { Flow::Continue } else { Flow::Cancel }
    }

    fn build_creative_mode_tab_contents(&self, _host: HostSide, _event: &mut BuildCreativeModeTabContentsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("build_creative_mode_tab_contents");
    }

    fn camera_read_note0() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("camera_read_note0");
    }

    fn capabilities() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("capabilities");
    }

    fn cauldron_level_changed(&self, _level: &dyn LevelHost, _event: &mut CauldronLevelChangedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("cauldron_level_changed") { Flow::Continue } else { Flow::Cancel }
    }

    fn chat_recipient(&self, _host: &mut dyn ServerHost, _event: &mut ChatRecipientEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("chat_recipient") { Flow::Continue } else { Flow::Cancel }
    }

    fn chunk_data_load(&self, _context: &dyn ChunkDiskHost, _event: &mut ChunkDataLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("chunk_data_load");
    }

    fn chunk_data_save(&self, _context: &dyn ChunkDiskHost, _event: &mut ChunkDataSaveEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("chunk_data_save");
    }

    fn chunk_load(&self, _host: &mut dyn ServerHost, _event: &mut ChunkLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("chunk_load");
    }

    fn chunk_refs_note0() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("chunk_refs_note0");
    }

    fn chunk_sent(&self, _host: &mut dyn ServerHost, _event: &mut ChunkSentEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("chunk_sent");
    }

    fn chunk_ticket_level_updated(&self, _host: &mut dyn ServerHost, _event: &mut ChunkTicketLevelUpdatedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("chunk_ticket_level_updated");
    }

    fn chunk_unload(&self, _host: &mut dyn ServerHost, _event: &mut ChunkUnloadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("chunk_unload");
    }

    fn chunk_unwatch(&self, _host: &mut dyn ServerHost, _event: &mut ChunkUnwatchEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("chunk_unwatch");
    }

    fn chunk_watch(&self, _host: &mut dyn ServerHost, _event: &mut ChunkWatchEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("chunk_watch");
    }

    fn client_attack_target(&self, _host: &mut dyn ClientHost, _event: &mut ClientAttackTargetEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("client_attack_target") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_block_changed(&self, _host: &dyn ClientHost, _event: &mut ClientBlockChangedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_block_changed");
    }

    fn client_chat(&self, _host: &mut dyn ClientHost, _event: &mut ClientChatEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("client_chat") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_chat_received(&self, _host: &mut dyn ClientHost, _event: &mut ClientChatReceivedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("client_chat_received") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_chunk_load(&self, _host: &mut dyn ClientHost, _event: &mut ClientChunkLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_chunk_load");
    }

    fn client_chunk_unload(&self, _host: &mut dyn ClientHost, _event: &mut ClientChunkUnloadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_chunk_unload");
    }

    fn client_fireworks() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_fireworks");
    }

    fn client_level_load(&self, _host: &mut dyn ClientHost, _event: &mut ClientLevelLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_level_load");
    }

    fn client_level_unload(&self, _host: &mut dyn ClientHost, _event: &mut ClientLevelUnloadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_level_unload");
    }

    fn client_mining_predict(&self, _host: &dyn ClientHost, _event: &mut ClientMiningPredictEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("client_mining_predict") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_options_note0() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_options_note0");
    }

    fn client_packet_send(&self, _host: &dyn ClientHost, _event: &mut ClientPacketSendEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("client_packet_send") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_particle_add(&self, _event: &mut ClientParticleAddEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("client_particle_add") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_particles() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_particles");
    }

    fn client_pause_change_pre(&self, _host: &mut dyn ClientHost, _event: &mut ClientPauseChangePreEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("client_pause_change_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn client_pick(&self, _host: &mut dyn ClientHost, _event: &mut ClientPickEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_pick");
    }

    fn client_resources_reloaded(&self, _context: &dyn ClientReloadHost, _event: &mut ClientResourcesReloadedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_resources_reloaded");
    }

    fn client_server() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_server");
    }

    fn client_setup(&self, _context: &mut dyn ClientSetupContext, _event: &mut ClientSetupEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_setup");
    }

    fn client_take_item_entity(&self, _host: &dyn ClientHost, _event: &mut ClientTakeItemEntityEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("client_take_item_entity");
    }

    fn component_hover(&self, _host: &dyn ClientHost, _event: &mut ComponentHoverEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("component_hover") { Flow::Continue } else { Flow::Cancel }
    }

    fn component_types(&self, _context: &RegistrationContext, _event: &mut ComponentTypesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("component_types");
    }

    fn container_loot_filled(&self, _level: &dyn LevelHost, _event: &mut ContainerLootFilledEvent<'_, '_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("container_loot_filled");
    }

    fn container_opened(&self, _host: &mut dyn ServerHost, _event: &mut ContainerOpenedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("container_opened") { Flow::Continue } else { Flow::Cancel }
    }

    fn create_fluid_source(&self, _level: &dyn LevelHost, _event: &mut CreateFluidSourceEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("create_fluid_source");
    }

    fn create_skull_models(&self, _context: &RegistrationContext, _event: &mut CreateSkullModelsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("create_skull_models");
    }

    fn create_spawn_position(&self, _host: &mut dyn ServerHost, _event: &mut CreateSpawnPositionEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("create_spawn_position") { Flow::Continue } else { Flow::Cancel }
    }

    fn creative_slot(&self, _host: &mut dyn ServerHost, _event: &mut CreativeSlotEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("creative_slot") { Flow::Continue } else { Flow::Cancel }
    }

    fn critical_hit(&self, _host: HostSide, _event: &mut CriticalHitEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("critical_hit");
    }

    fn crop_grow_post(&self, _level: &mut dyn LevelRandomHost, _event: &mut CropGrowPostEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("crop_grow_post");
    }

    fn crop_grow_pre(&self, _level: &mut dyn LevelRandomHost, _event: &mut CropGrowPreEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("crop_grow_pre");
    }

    fn custom_click_action(&self, _host: &mut dyn ServerHost, _event: &mut CustomClickActionEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("custom_click_action") { Flow::Continue } else { Flow::Cancel }
    }

    fn customize_boss_event_progress(&self, _host: &dyn ClientHost, _event: &mut CustomizeBossEventProgressEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("customize_boss_event_progress") { Flow::Continue } else { Flow::Cancel }
    }

    fn data_maps_updated(&self, _context: &dyn ReloadContext, _event: &mut DataMapsUpdatedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("data_maps_updated");
    }

    fn data_pack_files(&self, _host: &mut dyn ServerHost, _event: &mut DataPackFilesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("data_pack_files");
    }

    fn datapack_sync(&self, _host: &mut dyn ServerHost, _event: &mut DatapackSyncEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("datapack_sync");
    }

    fn default_components_bound(&self, _context: &dyn ReloadContext, _event: &mut DefaultComponentsBoundEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("default_components_bound");
    }

    fn dragon_fight_tick(&self, _host: &mut dyn ServerHost, _event: &mut DragonFightTickEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("dragon_fight_tick") { Flow::Continue } else { Flow::Cancel }
    }

    fn draw_context() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("draw_context");
    }

    fn effect_particle_modification(&self, _host: &dyn Host, _event: &mut EffectParticleModificationEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("effect_particle_modification");
    }

    fn emissive(&self, _context: &RegistrationContext, _event: &mut EmissiveEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("emissive");
    }

    fn enchanted_block_loot(&self, _level_: &dyn LevelHost, _event: &mut EnchantedBlockLootEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("enchanted_block_loot");
    }

    fn enchanted_entity_loot(&self, _host: &mut dyn ServerHost, _event: &mut EnchantedEntityLootEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("enchanted_entity_loot");
    }

    fn enchantment_level_set(&self, _host: &mut dyn ServerHost, _event: &mut EnchantmentLevelSetEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("enchantment_level_set");
    }

    fn ender_entity_teleport(&self, _context: &dyn LoopContext, _event: &mut EnderEntityTeleportEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("ender_entity_teleport") { Flow::Continue } else { Flow::Cancel }
    }

    fn ender_pearl_teleport(&self, _host: &mut dyn ServerHost, _event: &mut EnderPearlTeleportEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("ender_pearl_teleport") { Flow::Continue } else { Flow::Cancel }
    }

    fn enderman_anger(&self, _host: &dyn Host, _event: &mut EndermanAngerEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("enderman_anger") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_break_door(&self, _host: &mut dyn ServerHost, _event: &mut EntityBreakDoorEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_break_door");
    }

    fn entity_breed(&self, _host: &mut dyn ServerHost, _event: &mut EntityBreedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_breed");
    }

    fn entity_change_block(&self, _host: &mut dyn ServerHost, _event: &mut EntityChangeBlockEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_change_block");
    }

    fn entity_change_block_pre(&self, _host: &mut dyn ServerHost, _event: &mut EntityChangeBlockPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("entity_change_block_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_constructing(&self, _host: HostSide, _event: &mut EntityConstructingEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_constructing");
    }

    fn entity_drop_item(&self, _host: &mut dyn ServerHost, _event: &mut EntityDropItemEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_drop_item");
    }

    fn entity_enter_block(&self, _host: &mut dyn ServerHost, _event: &mut EntityEnterBlockEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_enter_block");
    }

    fn entity_enter_love_mode(&self, _host: &mut dyn ServerHost, _event: &mut EntityEnterLoveModeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_enter_love_mode");
    }

    fn entity_entering_section(&self, _host: HostSide, _event: &mut EntityEnteringSectionEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_entering_section");
    }

    fn entity_interact_specific(&self, _host: &mut dyn ServerHost, _event: &mut EntityInteractSpecificEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("entity_interact_specific") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_invulnerability_check(&self, _level: LevelSide, _event: &mut EntityInvulnerabilityCheckEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_invulnerability_check");
    }

    fn entity_join_level(&self, _host: &mut dyn ServerHost, _event: &mut EntityJoinLevelEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("entity_join_level") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_leave_level(&self, _host: HostSide, _event: &mut EntityLeaveLevelEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_leave_level");
    }

    fn entity_mob_griefing(&self, _host: &dyn Host, _event: &mut EntityMobGriefingEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_mob_griefing");
    }

    fn entity_mount(&self, _host: &mut dyn ServerHost, _event: &mut EntityMountEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("entity_mount") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_move(&self, _context: &dyn LoopContext, _event: &mut EntityMoveEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("entity_move") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_outline(&self, _host: &dyn ClientHost, _event: &mut EntityOutlineEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_outline");
    }

    fn entity_place(&self, _host: &mut dyn ServerHost, _event: &mut EntityPlaceEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("entity_place") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_portal(&self, _host: &mut dyn ServerHost, _event: &mut EntityPortalEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_portal");
    }

    fn entity_pose_change(&self, _host: &mut dyn ServerHost, _event: &mut EntityPoseChangeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_pose_change");
    }

    fn entity_size(&self, _host: &dyn Host, _event: &mut EntitySizeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_size");
    }

    fn entity_struck_by_lightning(&self, _host: &mut dyn ServerHost, _event: &mut EntityStruckByLightningEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("entity_struck_by_lightning") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_tame(&self, _host: &mut dyn ServerHost, _event: &mut EntityTameEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_tame");
    }

    fn entity_teleport(&self, _host: &mut dyn ServerHost, _event: &mut EntityTeleportEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_teleport");
    }

    fn entity_tick_post(&self, _host: HostSide, _event: &mut EntityTickPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_tick_post");
    }

    fn entity_tick_pre(&self, _host: HostSide, _event: &mut EntityTickPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("entity_tick_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_toggle_glide(&self, _host: &mut dyn ServerHost, _event: &mut EntityToggleGlideEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_toggle_glide");
    }

    fn entity_travel_to_dimension(&self, _host: &mut dyn ServerHost, _event: &mut EntityTravelToDimensionEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("entity_travel_to_dimension") { Flow::Continue } else { Flow::Cancel }
    }

    fn entity_unleash(&self, _host: &mut dyn ServerHost, _event: &mut EntityUnleashEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("entity_unleash");
    }

    fn experience_orb_merge(&self, _host: &mut dyn ServerHost, _event: &mut ExperienceOrbMergeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("experience_orb_merge") { Flow::Continue } else { Flow::Cancel }
    }

    fn explosion_detonate(&self, _host: &mut dyn ServerHost, _event: &mut ExplosionDetonateEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("explosion_detonate");
    }

    fn explosion_knockback(&self, _host: &mut dyn ServerHost, _event: &mut ExplosionKnockbackEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("explosion_knockback");
    }

    fn explosion_start(&self, _host: &mut dyn ServerHost, _event: &mut ExplosionStartEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("explosion_start") { Flow::Continue } else { Flow::Cancel }
    }

    fn extend_poi_types(&self, _context: &RegistrationContext, _event: &mut ExtendPoiTypesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("extend_poi_types");
    }

    fn extract_block_screen_effect(&self, _host: &dyn ClientHost, _event: &mut ExtractBlockScreenEffectEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("extract_block_screen_effect") { Flow::Continue } else { Flow::Cancel }
    }

    fn farmland_trample(&self, _host: &mut dyn ServerHost, _event: &mut FarmlandTrampleEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("farmland_trample") { Flow::Continue } else { Flow::Cancel }
    }

    fn fill_bucket(&self, _host: &mut dyn ServerHost, _event: &mut FillBucketEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("fill_bucket") { Flow::Continue } else { Flow::Cancel }
    }

    fn finalize_spawn(&self, _host: &dyn Host, _event: &mut FinalizeSpawnEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("finalize_spawn") { Flow::Continue } else { Flow::Cancel }
    }

    fn flip_frame(&self, _host: &mut dyn ClientHost, _event: &mut FlipFrameEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("flip_frame");
    }

    fn fluid_flow(&self, _context: &dyn LoopContext, _event: &mut FluidFlowEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("fluid_flow");
    }

    fn fluid_level_change(&self, _level: &dyn LevelHost, _event: &mut FluidLevelChangeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("fluid_level_change") { Flow::Continue } else { Flow::Cancel }
    }

    fn fluid_passage(&self, _level: &dyn LevelHost, _event: &mut FluidPassageEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("fluid_passage");
    }

    fn fluid_place_block(&self, _level: &dyn LevelHost, _event: &mut FluidPlaceBlockEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("fluid_place_block") { Flow::Continue } else { Flow::Cancel }
    }

    fn fluid_tick(&self, _level: &dyn LevelHost, _event: &mut FluidTickEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("fluid_tick") { Flow::Continue } else { Flow::Cancel }
    }

    fn food_level_changed(&self, _host: &mut dyn ServerHost, _event: &mut FoodLevelChangedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("food_level_changed") { Flow::Continue } else { Flow::Cancel }
    }

    fn frame_graph_context() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("frame_graph_context");
    }

    fn frame_graph_setup(&self, _host: &dyn ClientHost, _event: &mut FrameGraphSetupEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("frame_graph_setup");
    }

    fn framerate_limit(&self, _host: &dyn ClientHost, _event: &mut FramerateLimitEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("framerate_limit");
    }

    fn game_shutting_down(&self, _host: HostSide, _event: &mut GameShuttingDownEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("game_shutting_down");
    }

    fn gaze_disguise(&self, _host: &dyn Host, _event: &mut GazeDisguiseEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("gaze_disguise");
    }

    fn general() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("general");
    }

    fn get_enchantment_level(&self, _event: &mut GetEnchantmentLevelEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("get_enchantment_level");
    }

    fn grindstone_place(&self, _host: &mut dyn ServerHost, _event: &mut GrindstonePlaceEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("grindstone_place") { Flow::Continue } else { Flow::Cancel }
    }

    fn grindstone_take(&self, _host: &mut dyn ServerHost, _event: &mut GrindstoneTakeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("grindstone_take") { Flow::Continue } else { Flow::Cancel }
    }

    fn gui_layer_pre(&self, _host: &dyn ClientHost, _event: &mut GuiLayerPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("gui_layer_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn hand_drawn(_hand: &mut HandDrawn<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("hand_drawn");
    }

    fn hanging_break(&self, _host: &mut dyn ServerHost, _event: &mut HangingBreakEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("hanging_break") { Flow::Continue } else { Flow::Cancel }
    }

    fn hanging_place(&self, _host: &mut dyn ServerHost, _event: &mut HangingPlaceEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("hanging_place") { Flow::Continue } else { Flow::Cancel }
    }

    fn hopper_pickup_item(&self, _level: &dyn LevelHost, _event: &mut HopperPickupItemEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("hopper_pickup_item") { Flow::Continue } else { Flow::Cancel }
    }

    fn input_options() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("input_options");
    }

    fn interaction_key_mapping_triggered(&self, _host: &mut dyn ClientHost, _event: &mut InteractionKeyMappingTriggeredEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("interaction_key_mapping_triggered") { Flow::Continue } else { Flow::Cancel }
    }

    fn inventory_block_start(&self, _host: &mut dyn ServerHost, _event: &mut InventoryBlockStartEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("inventory_block_start") { Flow::Continue } else { Flow::Cancel }
    }

    fn inventory_move_item(&self, _host: &dyn Host, _event: &mut InventoryMoveItemEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("inventory_move_item") { Flow::Continue } else { Flow::Cancel }
    }

    fn is_valid_book_shelf(&self, _host: &dyn Host, _event: &mut IsValidBookShelfEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("is_valid_book_shelf");
    }

    fn item_attribute_modifier(&self, _event: &mut ItemAttributeModifierEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_attribute_modifier");
    }

    fn item_components_note0() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_components_note0");
    }

    fn item_components_note1() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_components_note1");
    }

    fn item_components_note2() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_components_note2");
    }

    fn item_components_note3() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_components_note3");
    }

    fn item_components_note4() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_components_note4");
    }

    fn item_consumption_teleport(&self, _host: &mut dyn ServerHost, _event: &mut ItemConsumptionTeleportEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("item_consumption_teleport") { Flow::Continue } else { Flow::Cancel }
    }

    fn item_smelted(&self, _host: HostSide, _event: &mut ItemSmeltedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("item_smelted");
    }

    fn item_toss(&self, _host: &mut dyn ServerHost, _event: &mut ItemTossEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("item_toss") { Flow::Continue } else { Flow::Cancel }
    }

    fn items(&self, _context: &RegistrationContext, _event: &mut ItemsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("items");
    }

    fn key_mapping_pre(&self, _host: &mut dyn ClientHost, _event: &mut KeyMappingPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("key_mapping_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn leaves_decay(&self, _level: &dyn LevelHost, _event: &mut LeavesDecayEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("leaves_decay") { Flow::Continue } else { Flow::Cancel }
    }

    fn left_click_block(&self, _host: &mut dyn ServerHost, _event: &mut LeftClickBlockEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("left_click_block") { Flow::Continue } else { Flow::Cancel }
    }

    fn level_block_writes_note0() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("level_block_writes_note0");
    }

    fn level_block_writes_note1() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("level_block_writes_note1");
    }

    fn level_load(&self, _host: &mut dyn ServerHost, _event: &mut LevelLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("level_load");
    }

    fn level_reads_note0() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("level_reads_note0");
    }

    fn level_reads_note1() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("level_reads_note1");
    }

    fn level_reads_note2() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("level_reads_note2");
    }

    fn level_reads_note3() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("level_reads_note3");
    }

    fn level_reads_note4() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("level_reads_note4");
    }

    fn level_reads_note5() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("level_reads_note5");
    }

    fn level_save(&self, _host: &mut dyn ServerHost, _event: &mut LevelSaveEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("level_save");
    }

    fn level_tick_post(&self, _host: HostSide, _event: &mut LevelTickPostEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("level_tick_post");
    }

    fn level_tick_pre(&self, _host: HostSide, _event: &mut LevelTickPreEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("level_tick_pre");
    }

    fn level_unload(&self, _host: &mut dyn ServerHost, _event: &mut LevelUnloadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("level_unload");
    }

    fn lightning_strike(&self, _host: &mut dyn ServerHost, _event: &mut LightningStrikeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("lightning_strike") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_change_target(&self, _host: &dyn Host, _event: &mut LivingChangeTargetEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_change_target") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_conversion_pre(&self, _host: &mut dyn ServerHost, _event: &mut LivingConversionPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_conversion_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_damage_post(&self, _level: &mut dyn HitHost, _event: &mut LivingDamagePostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_damage_post");
    }

    fn living_damage_pre(&self, _level: &mut dyn HitHost, _event: &mut LivingDamagePreEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_damage_pre");
    }

    fn living_death(&self, _host: &mut dyn ServerHost, _event: &mut LivingDeathEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_death") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_death_message(&self, _host: &mut dyn ServerHost, _event: &mut LivingDeathMessageEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_death_message");
    }

    fn living_death_protection(&self, _level: &mut dyn HitHost, _event: &mut LivingDeathProtectionEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_death_protection");
    }

    fn living_destroy_block(&self, _host: &mut dyn ServerHost, _event: &mut LivingDestroyBlockEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_destroy_block") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_drops(&self, _host: &mut dyn ServerHost, _event: &mut LivingDropsEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_drops") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_drown(&self, _context: &dyn LoopContext, _event: &mut LivingDrownEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_drown") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_entity_use_item_finish(&self, _host: HostSide, _event: &mut LivingEntityUseItemFinishEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_entity_use_item_finish");
    }

    fn living_entity_use_item_start(&self, _host: HostSide, _event: &mut LivingEntityUseItemStartEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_entity_use_item_start") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_entity_use_item_stop(&self, _host: HostSide, _event: &mut LivingEntityUseItemStopEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_entity_use_item_stop") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_entity_use_item_tick(&self, _host: HostSide, _event: &mut LivingEntityUseItemTickEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_entity_use_item_tick") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_experience_drop(&self, _host: &mut dyn ServerHost, _event: &mut LivingExperienceDropEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_experience_drop") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_fall(&self, _context: &dyn LoopContext, _event: &mut LivingFallEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_fall") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_flying_speed(&self, _context: &dyn LoopContext, _event: &mut LivingFlyingSpeedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_flying_speed");
    }

    fn living_get_projectile(&self, _host: HostSide, _event: &mut LivingGetProjectileEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_get_projectile");
    }

    fn living_heal(&self, _context: &dyn LoopContext, _event: &mut LivingHealEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_heal") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_incoming_damage(&self, _level: &mut dyn HitHost, _event: &mut LivingIncomingDamageEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_incoming_damage") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_jump(&self, _context: &dyn LoopContext, _event: &mut LivingJumpEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_jump");
    }

    fn living_jump_power(&self, _context: &dyn LoopContext, _event: &mut LivingJumpPowerEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_jump_power");
    }

    fn living_knockback(&self, _level: &mut dyn LevelRandomHost, _event: &mut LivingKnockbackEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_knockback") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_model_posed(&self, _context: &dyn LoopContext, _event: &mut LivingModelPosedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_model_posed");
    }

    fn living_shield_block(&self, _level: &mut dyn HitHost, _event: &mut LivingShieldBlockEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_shield_block");
    }

    fn living_speed(&self, _context: &dyn LoopContext, _event: &mut LivingSpeedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_speed");
    }

    fn living_travel(&self, _context: &dyn LoopContext, _event: &mut LivingTravelEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_travel") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_travel_moved(&self, _context: &dyn LoopContext, _event: &mut LivingTravelMovedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_travel_moved");
    }

    fn living_use_totem(&self, _level: &mut dyn HitHost, _event: &mut LivingUseTotemEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("living_use_totem") { Flow::Continue } else { Flow::Cancel }
    }

    fn living_visibility(&self, _host: &dyn Host, _event: &mut LivingVisibilityEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("living_visibility");
    }

    fn loot_drops(&self, _host: &mut dyn ServerHost, _event: &mut LootDropsEvent<'_, '_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("loot_drops");
    }

    fn loot_table_load(&self, _context: &dyn DataLoadContext, _event: &mut LootTableLoadEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("loot_table_load");
    }

    fn map_decoration_types(&self, _context: &RegistrationContext, _event: &mut MapDecorationTypesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("map_decoration_types");
    }

    fn map_decorations(&self, _host: &dyn ClientHost, _event: &mut MapDecorationsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("map_decorations");
    }

    fn menu_links(&self, _host: &mut dyn ServerHost, _event: &mut MenuLinksEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("menu_links");
    }

    fn mob_despawn(&self, _host: &dyn Host, _event: &mut MobDespawnEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("mob_despawn");
    }

    fn mob_effect_expired(&self, _host: &dyn Host, _event: &mut MobEffectExpiredEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("mob_effect_expired") { Flow::Continue } else { Flow::Cancel }
    }

    fn mob_effect_remove(&self, _host: &mut dyn ServerHost, _event: &mut MobEffectRemoveEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("mob_effect_remove") { Flow::Continue } else { Flow::Cancel }
    }

    fn mob_spawn_placement_check(&self, _host: &dyn Host, _event: &mut MobSpawnPlacementCheckEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("mob_spawn_placement_check");
    }

    fn mob_spawn_position_check(&self, _host: &dyn Host, _event: &mut MobSpawnPositionCheckEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("mob_spawn_position_check");
    }

    fn mob_split(&self, _host: &mut dyn ServerHost, _event: &mut MobSplitEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("mob_split") { Flow::Continue } else { Flow::Cancel }
    }

    fn mod_mismatch(&self, _host: HostSide, _event: &mut ModMismatchEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("mod_mismatch");
    }

    fn modify_custom_spawners(&self, _host: &dyn Host, _event: &mut ModifyCustomSpawnersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("modify_custom_spawners");
    }

    fn modify_default_components(&self, _context: &dyn DataLoadContext, _event: &mut ModifyDefaultComponentsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("modify_default_components");
    }

    fn moisture_change(&self, _level: &dyn LevelHost, _event: &mut MoistureChangeEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("moisture_change") { Flow::Continue } else { Flow::Cancel }
    }

    fn mouse_button_pre(&self, _host: &mut dyn ClientHost, _event: &mut MouseButtonPreEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("mouse_button_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn mouse_scrolling(&self, _host: &mut dyn ClientHost, _event: &mut MouseScrollingEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("mouse_scrolling") { Flow::Continue } else { Flow::Cancel }
    }

    fn muffle_sounds_note() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("muffle_sounds_note");
    }

    fn music_layers(&self, _host: &dyn ClientHost, _event: &mut MusicLayersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("music_layers");
    }

    fn neighbor_notify(&self, _level: &dyn LevelHost, _event: &mut NeighborNotifyEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("neighbor_notify") { Flow::Continue } else { Flow::Cancel }
    }

    fn note_block_change(&self, _level: &dyn LevelHost, _event: &mut NoteBlockChangeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("note_block_change") { Flow::Continue } else { Flow::Cancel }
    }

    fn note_block_play(&self, _level: &dyn LevelHost, _event: &mut NoteBlockPlayEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("note_block_play") { Flow::Continue } else { Flow::Cancel }
    }

    fn open_chat() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("open_chat");
    }

    fn permissions_changed(&self, _host: &mut dyn ServerHost, _event: &mut PermissionsChangedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("permissions_changed") { Flow::Continue } else { Flow::Cancel }
    }

    fn pickup_xp(&self, _host: &mut dyn ServerHost, _event: &mut PickupXpEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("pickup_xp") { Flow::Continue } else { Flow::Cancel }
    }

    fn piston_post(&self, _level: &dyn LevelHost, _event: &mut PistonPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("piston_post");
    }

    fn piston_pre(&self, _level: &dyn LevelHost, _event: &mut PistonPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("piston_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn play_level_sound_at_entity(&self, _host: HostSide, _event: &mut PlayLevelSoundAtEntityEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("play_level_sound_at_entity") { Flow::Continue } else { Flow::Cancel }
    }

    fn play_level_sound_at_position(&self, _host: HostSide, _event: &mut PlayLevelSoundAtPositionEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("play_level_sound_at_position") { Flow::Continue } else { Flow::Cancel }
    }

    fn play_sound_source(&self, _context: &dyn LoopContext, _event: &mut PlaySoundSourceEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("play_sound_source");
    }

    fn play_streaming_source(&self, _context: &dyn LoopContext, _event: &mut PlayStreamingSourceEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("play_streaming_source");
    }

    fn player_arm_swing(&self, _host: &mut dyn ServerHost, _event: &mut PlayerArmSwingEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_arm_swing");
    }

    fn player_attack_cooldown_reset(&self, _host: &mut dyn ServerHost, _event: &mut PlayerAttackCooldownResetEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_attack_cooldown_reset");
    }

    fn player_bed_enter(&self, _host: &mut dyn ServerHost, _event: &mut PlayerBedEnterEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_bed_enter") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_bots() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_bots");
    }

    fn player_break_speed(&self, _host: HostSide, _event: &mut PlayerBreakSpeedEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_break_speed") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_bucket_entity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerBucketEntityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_bucket_entity");
    }

    fn player_client_brand_note0() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_client_brand_note0");
    }

    fn player_command(&self, _host: &mut dyn ServerHost, _event: &mut PlayerCommandEvent<'_, '_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_command") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_destroy_item(&self, _host: HostSide, _event: &mut PlayerDestroyItemEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_destroy_item");
    }

    fn player_destroyed_block(&self, _host: HostSide, _event: &mut PlayerDestroyedBlockEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_destroyed_block");
    }

    fn player_edit_book(&self, _host: &mut dyn ServerHost, _event: &mut PlayerEditBookEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_edit_book") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_exp_cooldown_change(&self, _host: &mut dyn ServerHost, _event: &mut PlayerExpCooldownChangeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_exp_cooldown_change");
    }

    fn player_fish(&self, _host: &mut dyn ServerHost, _event: &mut PlayerFishEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_fish") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_game_mode_changed(&self, _host: &mut dyn ServerHost, _event: &mut PlayerGameModeChangedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_game_mode_changed") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_handshake(&self, _host: &mut dyn ServerHost, _event: &mut PlayerHandshakeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_handshake") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_harvest_check(&self, _host: HostSide, _event: &mut PlayerHarvestCheckEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_harvest_check");
    }

    fn player_heart_type(&self, _host: &mut dyn ClientHost, _event: &mut PlayerHeartTypeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_heart_type");
    }

    fn player_input(&self, _host: &mut dyn ServerHost, _event: &mut PlayerInputEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_input");
    }

    fn player_inventory_ops_note0() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_inventory_ops_note0");
    }

    fn player_item_cooldown(&self, _host: &mut dyn ServerHost, _event: &mut PlayerItemCooldownEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_item_cooldown") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_item_frame_change(&self, _host: &mut dyn ServerHost, _event: &mut PlayerItemFrameChangeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_item_frame_change");
    }

    fn player_level_change(&self, _host: &mut dyn ServerHost, _event: &mut PlayerLevelChangeEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_level_change");
    }

    fn player_login_profile(&self, _host: &mut dyn ServerHost, _event: &mut PlayerLoginProfileEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_login_profile");
    }

    fn player_move(&self, _host: &mut dyn ServerHost, _event: &mut PlayerMoveEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_move") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_name_entity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerNameEntityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_name_entity");
    }

    fn player_name_format(&self, _context: &dyn LoopContext, _event: &mut PlayerNameFormatEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_name_format");
    }

    fn player_passage_cross(&self, _host: &mut dyn ServerHost, _event: &mut PlayerPassageCrossEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_passage_cross") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_pick_item(&self, _host: &mut dyn ServerHost, _event: &mut PlayerPickItemEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_pick_item") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_recipe_discovered(&self, _host: &mut dyn ServerHost, _event: &mut PlayerRecipeDiscoveredEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_recipe_discovered") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_send_map() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_send_map");
    }

    fn player_set_spawn(&self, _host: &mut dyn ServerHost, _event: &mut PlayerSetSpawnEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_set_spawn") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_shear_entity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerShearEntityEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_shear_entity") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_start_spectating_entity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerStartSpectatingEntityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_start_spectating_entity");
    }

    fn player_start_tracking(&self, _host: &mut dyn ServerHost, _event: &mut PlayerStartTrackingEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_start_tracking");
    }

    fn player_stat_award(&self, _host: &mut dyn ServerHost, _event: &mut PlayerStatAwardEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_stat_award") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_stats_note0() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_stats_note0");
    }

    fn player_stays_on_ground_surface(&self, _context: &dyn LoopContext, _event: &mut PlayerStaysOnGroundSurfaceEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_stays_on_ground_surface");
    }

    fn player_stop_spectating_entity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerStopSpectatingEntityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_stop_spectating_entity");
    }

    fn player_stop_tracking(&self, _host: &mut dyn ServerHost, _event: &mut PlayerStopTrackingEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_stop_tracking");
    }

    fn player_swap_hands(&self, _host: &mut dyn ServerHost, _event: &mut PlayerSwapHandsEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_swap_hands") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_switch_hotbar_slot_pre(&self, _host: &mut dyn ServerHost, _event: &mut PlayerSwitchHotbarSlotPreEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_switch_hotbar_slot_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_tab_list_name_format(&self, _context: &dyn LoopContext, _event: &mut PlayerTabListNameFormatEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_tab_list_name_format");
    }

    fn player_teleport_end_gateway(&self, _host: &mut dyn ServerHost, _event: &mut PlayerTeleportEndGatewayEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_teleport_end_gateway") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_tick_post(&self, _host: HostSide, _event: &mut PlayerTickPostEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_tick_post");
    }

    fn player_tick_pre(&self, _host: HostSide, _event: &mut PlayerTickPreEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_tick_pre");
    }

    fn player_toggle_entity_age_lock(&self, _host: &mut dyn ServerHost, _event: &mut PlayerToggleEntityAgeLockEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_toggle_entity_age_lock");
    }

    fn player_toggle_flight(&self, _host: &mut dyn ServerHost, _event: &mut PlayerToggleFlightEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_toggle_flight") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_turn(&self, _host: &dyn ClientHost, _event: &mut PlayerTurnEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_turn");
    }

    fn player_unleash_entity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerUnleashEntityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_unleash_entity");
    }

    fn player_velocity(&self, _host: &mut dyn ServerHost, _event: &mut PlayerVelocityEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("player_velocity");
    }

    fn player_xp_change(&self, _host: &mut dyn ServerHost, _event: &mut PlayerXpChangeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_xp_change") { Flow::Continue } else { Flow::Cancel }
    }

    fn player_xp_level_change(&self, _host: &mut dyn ServerHost, _event: &mut PlayerXpLevelChangeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("player_xp_level_change") { Flow::Continue } else { Flow::Cancel }
    }

    fn portal_spawn(&self, _level: &dyn LevelHost, _event: &mut PortalSpawnEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("portal_spawn") { Flow::Continue } else { Flow::Cancel }
    }

    fn potential_spawns(&self, _host: &dyn Host, _event: &mut PotentialSpawnsEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("potential_spawns") { Flow::Continue } else { Flow::Cancel }
    }

    fn potion_brew_pre(&self, _host: &mut dyn ServerHost, _event: &mut PotionBrewPreEvent<'_, '_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("potion_brew_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn prepare_render_buffers(&self, _host: &dyn ClientHost, _event: &mut PrepareRenderBuffersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("prepare_render_buffers");
    }

    fn prepare_render_buffers_context() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("prepare_render_buffers_context");
    }

    fn projectile_impact(&self, _host: &mut dyn ServerHost, _event: &mut ProjectileImpactEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("projectile_impact") { Flow::Continue } else { Flow::Cancel }
    }

    fn recipe_book_categories(&self, _host: HostSide, _event: &mut RecipeBookCategoriesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("recipe_book_categories");
    }

    fn recipe_property_sets(&self, _context: &dyn DataLoadContext, _event: &mut RecipePropertySetsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("recipe_property_sets");
    }

    fn recipe_sources(&self, _host: &mut dyn ServerHost, _event: &mut RecipeSourcesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("recipe_sources");
    }

    fn refresh_commands() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("refresh_commands");
    }

    fn register_block_state_models(&self, _context: &RegistrationContext, _event: &mut RegisterBlockStateModelsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_block_state_models");
    }

    fn register_block_tint_sources(&self, _context: &RegistrationContext, _event: &mut RegisterBlockTintSourcesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_block_tint_sources");
    }

    fn register_cauldron_fluid_content(&self, _context: &RegistrationContext, _event: &mut RegisterCauldronFluidContentEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_cauldron_fluid_content");
    }

    fn register_cauldron_interaction(&self, _context: &RegistrationContext, _event: &mut RegisterCauldronInteractionEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_cauldron_interaction");
    }

    fn register_client_commands(&self, _host: &mut dyn ClientHost, _event: &mut RegisterClientCommandsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_client_commands");
    }

    fn register_client_item_extensions(&self, _context: &RegistrationContext, _event: &mut RegisterClientItemExtensionsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_client_item_extensions");
    }

    fn register_client_tooltip_component_factories(&self, _context: &RegistrationContext, _event: &mut RegisterClientTooltipComponentFactoriesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_client_tooltip_component_factories");
    }

    fn register_color_resolvers(&self, _context: &RegistrationContext, _event: &mut RegisterColorResolversEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_color_resolvers");
    }

    fn register_commands(&self, _host: &mut dyn ServerHost, _event: &mut RegisterCommandsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_commands");
    }

    fn register_debug_entries(&self, _context: &RegistrationContext, _event: &mut RegisterDebugEntriesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_debug_entries");
    }

    fn register_debug_renderers(&self, _context: &RegistrationContext, _event: &mut RegisterDebugRenderersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_debug_renderers");
    }

    fn register_dimension_transition_screen(&self, _context: &RegistrationContext, _event: &mut RegisterDimensionTransitionScreenEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_dimension_transition_screen");
    }

    fn register_enchantment_effects(&self, _context: &RegistrationContext, _event: &mut RegisterEnchantmentEffectsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_enchantment_effects");
    }

    fn register_entity_layers(&self, _context: &RegistrationContext, _event: &mut RegisterEntityLayersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_entity_layers");
    }

    fn register_entity_renderers(&self, _context: &RegistrationContext, _event: &mut RegisterEntityRenderersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_entity_renderers");
    }

    fn register_entity_spectator_shaders(&self, _context: &RegistrationContext, _event: &mut RegisterEntitySpectatorShadersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_entity_spectator_shaders");
    }

    fn register_fluid_models(&self, _context: &RegistrationContext, _event: &mut RegisterFluidModelsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_fluid_models");
    }

    fn register_game_tests(&self, _host: &dyn Host, _event: &mut RegisterGameTestsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_game_tests");
    }

    fn register_gui_layers(&self, _context: &RegistrationContext, _event: &mut RegisterGuiLayersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_gui_layers");
    }

    fn register_item_models(&self, _context: &RegistrationContext, _event: &mut RegisterItemModelsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_item_models");
    }

    fn register_item_tint_sources(&self, _context: &RegistrationContext, _event: &mut RegisterItemTintSourcesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_item_tint_sources");
    }

    fn register_json_animation_types(&self, _context: &RegistrationContext, _event: &mut RegisterJsonAnimationTypesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_json_animation_types");
    }

    fn register_layer_definitions(&self, _context: &RegistrationContext, _event: &mut RegisterLayerDefinitionsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_layer_definitions");
    }

    fn register_model_loaders(&self, _context: &RegistrationContext, _event: &mut RegisterModelLoadersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_model_loaders");
    }

    fn register_particle_groups(&self, _context: &RegistrationContext, _event: &mut RegisterParticleGroupsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_particle_groups");
    }

    fn register_particle_providers(&self, _context: &RegistrationContext, _event: &mut RegisterParticleProvidersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_particle_providers");
    }

    fn register_pipeline_modifiers(&self, _context: &RegistrationContext, _event: &mut RegisterPipelineModifiersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_pipeline_modifiers");
    }

    fn register_preset_editors(&self, _context: &RegistrationContext, _event: &mut RegisterPresetEditorsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_preset_editors");
    }

    fn register_range_select_item_model_property(&self, _context: &RegistrationContext, _event: &mut RegisterRangeSelectItemModelPropertyEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_range_select_item_model_property");
    }

    fn register_render_controls(&self, _context: &RegistrationContext, _event: &mut RegisterRenderControlsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_render_controls");
    }

    fn register_render_pipelines(&self, _context: &RegistrationContext, _event: &mut RegisterRenderPipelinesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_render_pipelines");
    }

    fn register_render_state_modifiers(&self, _context: &RegistrationContext, _event: &mut RegisterRenderStateModifiersEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_render_state_modifiers");
    }

    fn register_select_item_model_property(&self, _context: &RegistrationContext, _event: &mut RegisterSelectItemModelPropertyEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_select_item_model_property");
    }

    fn register_special_model_renderer(&self, _context: &RegistrationContext, _event: &mut RegisterSpecialModelRendererEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_special_model_renderer");
    }

    fn register_sprite_sources(&self, _context: &RegistrationContext, _event: &mut RegisterSpriteSourcesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_sprite_sources");
    }

    fn register_texture_atlases(&self, _context: &RegistrationContext, _event: &mut RegisterTextureAtlasesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_texture_atlases");
    }

    fn register_villager_professions(&self, _context: &RegistrationContext, _event: &mut RegisterVillagerProfessionsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("register_villager_professions");
    }

    fn render_arm(&self, _host: &dyn ClientHost, _event: &mut RenderArmEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("render_arm") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_fog(&self, _host: &dyn ClientHost, _event: &mut RenderFogEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("render_fog");
    }

    fn render_frame_post(&self, _host: &mut dyn ClientHost, _event: &mut RenderFramePostEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("render_frame_post");
    }

    fn render_frame_pre(&self, _host: &mut dyn ClientHost, _event: &mut RenderFramePreEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("render_frame_pre");
    }

    fn render_gui_post(&self, _host: &dyn ClientHost, _event: &mut RenderGuiPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("render_gui_post");
    }

    fn render_gui_pre(&self, _host: &dyn ClientHost, _event: &mut RenderGuiPreEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("render_gui_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_hand(&self, _host: &dyn ClientHost, _event: &mut RenderHandEvent<'_, '_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("render_hand") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_item_in_frame(&self, _host: &dyn ClientHost, _event: &mut RenderItemInFrameEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("render_item_in_frame") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_level_stage(&self, _host: &dyn ClientHost, _event: &mut RenderLevelStageEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("render_level_stage");
    }

    fn render_level_stage_context() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("render_level_stage_context");
    }

    fn render_living_post(&self, _host: &dyn ClientHost, _event: &mut RenderLivingPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("render_living_post");
    }

    fn render_living_pre(&self, _host: &dyn ClientHost, _event: &mut RenderLivingPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("render_living_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_name_tag_can_render(&self, _host: &dyn ClientHost, _event: &mut RenderNameTagCanRenderEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("render_name_tag_can_render");
    }

    fn render_name_tag_do_render(&self, _host: &dyn ClientHost, _event: &mut RenderNameTagDoRenderEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("render_name_tag_do_render") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_needs(_needs: &mut RenderNeeds) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("render_needs");
    }

    fn render_player_post(&self, _host: &dyn ClientHost, _event: &mut RenderPlayerPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("render_player_post");
    }

    fn render_player_pre(&self, _host: &dyn ClientHost, _event: &mut RenderPlayerPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("render_player_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_tooltip_gather_components(&self, _host: &dyn ClientHost, _event: &mut RenderTooltipGatherComponentsEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("render_tooltip_gather_components") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_tooltip_pre(&self, _host: &dyn ClientHost, _event: &mut RenderTooltipPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("render_tooltip_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn render_tooltip_texture(&self, _host: &dyn ClientHost, _event: &mut RenderTooltipTextureEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("render_tooltip_texture");
    }

    fn render_view_transform(&self, _host: &dyn ClientHost, _event: &mut RenderViewTransformEvent<'_, '_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("render_view_transform");
    }

    fn resolve_player_skin(&self, _host: &dyn ClientHost, _event: &mut ResolvePlayerSkinEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("resolve_player_skin");
    }

    fn right_click_block(&self, _host: HostSide, _event: &mut RightClickBlockEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("right_click_block") { Flow::Continue } else { Flow::Cancel }
    }

    fn right_click_item(&self, _host: HostSide, _event: &mut RightClickItemEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("right_click_item") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_char_typed_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenCharTypedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_char_typed_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_exclusion_areas(&self, _host: &dyn ClientHost, _event: &mut ScreenExclusionAreasEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_exclusion_areas");
    }

    fn screen_init_pre(&self, _host: &dyn ClientHost, _event: &mut ScreenInitPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_init_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_key_pressed_post(&self, _host: &mut dyn ClientHost, _event: &mut ScreenKeyPressedPostEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_key_pressed_post") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_key_pressed_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenKeyPressedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_key_pressed_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_key_released_post(&self, _host: &mut dyn ClientHost, _event: &mut ScreenKeyReleasedPostEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_key_released_post") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_key_released_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenKeyReleasedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_key_released_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_mouse_button_pressed_post(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseButtonPressedPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_mouse_button_pressed_post");
    }

    fn screen_mouse_button_pressed_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseButtonPressedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_mouse_button_pressed_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_mouse_button_released_post(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseButtonReleasedPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_mouse_button_released_post");
    }

    fn screen_mouse_button_released_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseButtonReleasedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_mouse_button_released_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_mouse_dragged_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseDraggedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_mouse_dragged_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_mouse_moved_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseMovedPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_mouse_moved_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_mouse_scrolled_pre(&self, _host: &mut dyn ClientHost, _event: &mut ScreenMouseScrolledPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_mouse_scrolled_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_preedit_pre(&self, _host: &dyn ClientHost, _event: &mut ScreenPreeditPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_preedit_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_render_background(&self, _host: &dyn ClientHost, _event: &mut ScreenRenderBackgroundEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_render_background");
    }

    fn screen_render_foreground(&self, _host: &dyn ClientHost, _event: &mut ScreenRenderForegroundEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_render_foreground");
    }

    fn screen_render_inventory_mob_effects(&self, _host: &dyn ClientHost, _event: &mut ScreenRenderInventoryMobEffectsEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_render_inventory_mob_effects") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_render_post(&self, _host: &dyn ClientHost, _event: &mut ScreenRenderPostEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_render_post");
    }

    fn screen_render_pre(&self, _host: &dyn ClientHost, _event: &mut ScreenRenderPreEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_render_pre") { Flow::Continue } else { Flow::Cancel }
    }

    fn screen_room(&self, _host: &dyn ClientHost, _event: &mut ScreenRoomEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("screen_room");
    }

    fn screen_transparent_background(&self, _host: &dyn ClientHost, _event: &mut ScreenTransparentBackgroundEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screen_transparent_background") { Flow::Continue } else { Flow::Cancel }
    }

    fn screenshot(&self, _host: &mut dyn ClientHost, _event: &mut ScreenshotEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("screenshot") { Flow::Continue } else { Flow::Cancel }
    }

    fn server_chat(&self, _host: &mut dyn ServerHost, _event: &mut ServerChatEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("server_chat") { Flow::Continue } else { Flow::Cancel }
    }

    fn server_level_event(&self, _host: &mut dyn ServerHost, _event: &mut ServerLevelEventEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("server_level_event") { Flow::Continue } else { Flow::Cancel }
    }

    fn setting_changed(&self, _host: &dyn Host, _event: &mut SettingChangedEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("setting_changed");
    }

    fn sign_changed(&self, _host: &mut dyn ServerHost, _event: &mut SignChangedEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("sign_changed") { Flow::Continue } else { Flow::Cancel }
    }

    fn sleep_finished_time(&self, _host: &mut dyn ServerHost, _event: &mut SleepFinishedTimeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("sleep_finished_time") { Flow::Continue } else { Flow::Cancel }
    }

    fn sleep_skip_night(&self, _host: &mut dyn ServerHost, _event: &mut SleepSkipNightEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("sleep_skip_night") { Flow::Continue } else { Flow::Cancel }
    }

    fn sleep_status_announce(&self, _host: &mut dyn ServerHost, _event: &mut SleepStatusAnnounceEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("sleep_status_announce") { Flow::Continue } else { Flow::Cancel }
    }

    fn sleepers_needed(&self, _host: &dyn Host, _event: &mut SleepersNeededEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("sleepers_needed");
    }

    fn sound_engine_load(&self, _context: &dyn LoopContext, _event: &mut SoundEngineLoadEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("sound_engine_load");
    }

    fn sound_play() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("sound_play");
    }

    fn spawner_active(&self, _host: &dyn Host, _event: &mut SpawnerActiveEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("spawner_active");
    }

    fn sponge_absorb(&self, _level: &dyn LevelHost, _event: &mut SpongeAbsorbEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("sponge_absorb");
    }

    fn spread_players_teleport(&self, _host: &mut dyn ServerHost, _event: &mut SpreadPlayersTeleportEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("spread_players_teleport") { Flow::Continue } else { Flow::Cancel }
    }

    fn standalone_models(&self, _context: &RegistrationContext, _event: &mut StandaloneModelsEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("standalone_models");
    }

    fn substitute_inline_images(&self, _host: &dyn ClientHost, _event: &mut SubstituteInlineImagesEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("substitute_inline_images");
    }

    fn sweep_attack(&self, _host: HostSide, _event: &mut SweepAttackEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("sweep_attack") { Flow::Continue } else { Flow::Cancel }
    }

    fn tab_complete(&self, _host: &mut dyn ServerHost, _event: &mut TabCompleteEvent<'_, '_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("tab_complete");
    }

    fn tags_updated(&self, _context: &dyn ReloadContext, _event: &mut TagsUpdatedEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("tags_updated");
    }

    fn teleport_command(&self, _host: &mut dyn ServerHost, _event: &mut TeleportCommandEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("teleport_command") { Flow::Continue } else { Flow::Cancel }
    }

    fn tick_target_millis(&self, _host: &dyn ClientHost, _event: &mut TickTargetMillisEvent) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("tick_target_millis");
    }

    fn tick_weather_effects(&self, _host: &dyn ClientHost, _event: &mut TickWeatherEffectsEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("tick_weather_effects") { Flow::Continue } else { Flow::Cancel }
    }

    fn time_skip(&self, _host: &mut dyn ServerHost, _event: &mut TimeSkipEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("time_skip") { Flow::Continue } else { Flow::Cancel }
    }

    fn tnt_primed(&self, _host: &mut dyn ServerHost, _event: &mut TntPrimedEvent) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("tnt_primed") { Flow::Continue } else { Flow::Cancel }
    }

    fn toast_add(&self, _host: &dyn ClientHost, _event: &mut ToastAddEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("toast_add") { Flow::Continue } else { Flow::Cancel }
    }

    fn trade_with_villager(&self, _host: &mut dyn ServerHost, _event: &mut TradeWithVillagerEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("trade_with_villager");
    }

    fn use_item_on_block(&self, _host: HostSide, _event: &mut UseItemOnBlockEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("use_item_on_block") { Flow::Continue } else { Flow::Cancel }
    }

    fn vanilla_game_event(&self, _host: &mut dyn ServerHost, _event_: &mut VanillaGameEventEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("vanilla_game_event") { Flow::Continue } else { Flow::Cancel }
    }

    fn vehicle_damage(&self, _host: &mut dyn ServerHost, _event: &mut VehicleDamageEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("vehicle_damage") { Flow::Continue } else { Flow::Cancel }
    }

    fn viewed_level_sound(&self, _host: &mut dyn ClientHost, _event: &mut ViewedLevelSoundEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("viewed_level_sound");
    }

    fn village_siege(&self, _host: &mut dyn ServerHost, _event: &mut VillageSiegeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("village_siege") { Flow::Continue } else { Flow::Cancel }
    }

    fn weather_change(&self, _host: &mut dyn ServerHost, _event: &mut WeatherChangeEvent<'_>) -> Flow {
        if ensure_runtime().is_err() {
            return Flow::Continue;
        }
        if jni::dispatch_hook("weather_change") { Flow::Continue } else { Flow::Cancel }
    }

    fn wind_burst(&self, _host: &mut dyn ServerHost, _event: &mut WindBurstEvent<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("wind_burst");
    }

    fn window_focused() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("window_focused");
    }

    fn world_border() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("world_border");
    }

    fn world_draw_context() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("world_draw_context");
    }

    fn world_drawn(_world: &mut WorldDrawn<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("world_drawn");
    }

    fn world_edits() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("world_edits");
    }

    fn world_seed() {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("world_seed");
    }

    fn world_view_drawn(_view: &mut WorldViewDrawn<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("world_view_drawn");
    }

    fn world_views(_views: &mut WorldViews<'_>) {
        if ensure_runtime().is_err() {
            return;
        }
        let _ = jni::dispatch_hook("world_views");
    }
