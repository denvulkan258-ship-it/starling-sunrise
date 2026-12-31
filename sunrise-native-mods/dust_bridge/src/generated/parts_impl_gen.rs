// Auto-generated Java-backed Part trait bridges for dust_bridge (Phase 3 real bodies)

pub struct DustFluidPart { pub id: String }
#[mod_api::sunrise_part]
impl FluidPart for DustFluidPart {
    fn fluid_subscribed(&self) -> &'static [Option<mod_api::HookId>] {
        &[]
    }
    fn fluid_rules(&self, _level: &dyn LevelHost, _event: &mut FluidRulesEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("fluid_rules", &payload);
    }
}

pub struct DustMobEffectPart { pub id: String }
#[mod_api::sunrise_part]
impl MobEffectPart for DustMobEffectPart {
    fn effect_subscribed(&self) -> &'static [Option<mod_api::HookId>] {
        &[]
    }
    fn apply_effect_tick(&self, _host: &dyn Host, _event: &mut ApplyEffectTickEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("apply_effect_tick", &payload);
    }
    fn on_effect_added(&self, _host: &mut dyn ServerHost, _event: &mut OnEffectAddedEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_effect_added", &payload);
    }
    fn should_apply_effect_tick_this_tick(&self, _host: &dyn Host, _event: &mut ShouldApplyEffectTickThisTickEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("should_apply_effect_tick_this_tick", &payload);
    }
}

pub struct DustEntityPart { pub id: String }
#[mod_api::sunrise_part]
impl EntityPart for DustEntityPart {
    fn entity_subscribed(&self) -> &'static [Option<mod_api::HookId>] {
        &[]
    }
    fn can_rider_interact(&self, _event: &mut CanRiderInteractEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_rider_interact", &payload);
    }
    fn general_entity_hurt(&self, _event: &mut GeneralEntityHurtEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("general_entity_hurt", &payload);
    }
    fn general_entity_tick(&self, _event: &mut GeneralEntityTickEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("general_entity_tick", &payload);
    }
    fn on_sheared(&self, _host: HostSide, _event: &mut OnShearedEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_sheared", &payload);
    }
    fn register_behaviors(&self, _host: &mut dyn ServerHost, _event: &mut RegisterBehaviorsEvent<'_, '_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("register_behaviors", &payload);
    }
    fn register_goals(&self, _host: &mut dyn ServerHost, _event: &mut RegisterGoalsEvent<'_, '_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("register_goals", &payload);
    }
    fn spawn_cluster_size(&self, _host: &dyn Host, _event: &mut SpawnClusterSizeEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("spawn_cluster_size", &payload);
    }

    fn is_shearable(&self, _host: mod_api::HostSide, _event: &mut mod_api::IsShearableEvent<'_>) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_shearable", &payload);
        None
    }

    fn rider_position(&self, _host: &dyn mod_api::Host, _event: &mut mod_api::RiderPositionEvent) -> Option<[f64; 3]> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("rider_position", &payload);
        None
    }
}

pub struct DustMenuPart { pub id: String }
#[mod_api::sunrise_part]
impl MenuPart for DustMenuPart {
    fn menu_subscribed(&self) -> &'static [Option<mod_api::HookId>] {
        &[]
    }
    fn menu_button(&self, _event: &mut MenuButtonEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("menu_button", &payload);
    }
    fn menu_button_valid(&self, _host: &dyn Host, _event: &mut MenuButtonValidEvent<'_>) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("menu_button_valid", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn menu_clicked(&self, _host: &mut dyn ServerHost, _event: &mut MenuClickedEvent<'_>) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("menu_clicked", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn menu_pick_all(&self, _host: &dyn Host, _event: &mut MenuPickAllEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("menu_pick_all", &payload);
    }
    fn menu_removed(&self, _host: &mut dyn ServerHost, _event: &mut MenuRemovedEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("menu_removed", &payload);
    }
    fn menu_slot_changed(&self, _host: &mut dyn ServerHost, _event: &mut MenuSlotChangedEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("menu_slot_changed", &payload);
    }
    fn menu_slot_rules(&self, _host: &dyn Host, _event: &mut MenuSlotRulesEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("menu_slot_rules", &payload);
    }
    fn menu_slot_take(&self, _event: &mut MenuSlotTakeEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("menu_slot_take", &payload);
    }
    fn menu_still_valid(&self, _context: &dyn LoopContext, _event: &mut MenuStillValidEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("menu_still_valid", &payload);
    }
    fn recipe_book_ghost(&self, _host: &dyn ClientHost, _event: &mut RecipeBookGhostEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("recipe_book_ghost", &payload);
    }
    fn recipe_book_place(&self, _host: &mut dyn ServerHost, _event: &mut RecipeBookPlaceEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("recipe_book_place", &payload);
    }

    fn menu_transfer(&self, _host: &mut dyn mod_api::ServerHost, _event: &mut mod_api::MenuTransferEvent<'_>) -> Option<mod_api::RecipeTransferResult> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("menu_transfer", &payload);
        None
    }
}

pub struct DustBlockEntityPart { pub id: String }
#[mod_api::sunrise_part]
impl BlockEntityPart for DustBlockEntityPart {
    fn block_entity_subscribed(&self) -> &'static [Option<mod_api::HookId>] {
        &[]
    }
    fn block_entity_client_tick(&self, _event: &mut BlockEntityClientTickEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_entity_client_tick", &payload);
    }
    fn block_entity_data_received(&self, _event: &mut BlockEntityDataReceivedEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_entity_data_received", &payload);
    }
    fn block_entity_load_additional(&self, _event: &mut BlockEntityLoadAdditionalEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_entity_load_additional", &payload);
    }
    fn block_entity_on_load(&self, _event: &mut BlockEntityOnLoadEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_entity_on_load", &payload);
    }
    fn block_entity_render_bounding_box(&self, _host: &dyn ClientHost, _event: &mut BlockEntityRenderBoundingBoxEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_entity_render_bounding_box", &payload);
    }
    fn block_entity_save_additional(&self, _level_: &dyn LevelHost, _event: &mut BlockEntitySaveAdditionalEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_entity_save_additional", &payload);
    }
    fn block_entity_submit(&self, _host: &dyn ClientHost, _event: &mut BlockEntitySubmitEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_entity_submit", &payload);
    }
    fn block_entity_tick(&self, _event: &mut BlockEntityTickEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_entity_tick", &payload);
    }
    fn block_entity_view_distance(&self, _host: &dyn ClientHost, _event: &mut BlockEntityViewDistanceEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_entity_view_distance", &payload);
    }
    fn menu_quick_move(&self, _event: &mut MenuQuickMoveEvent<'_>) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("menu_quick_move", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn on_chunk_unloaded(&self, _host: HostSide, _event: &mut OnChunkUnloadedEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_chunk_unloaded", &payload);
    }
    fn pre_remove_side_effects(&self, _level: &mut dyn LevelRandomHost, _event: &mut PreRemoveSideEffectsEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("pre_remove_side_effects", &payload);
    }
    fn stateful_block_entity(&self, _host: &dyn Host, _event: &mut StatefulBlockEntityEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("stateful_block_entity", &payload);
    }

    fn block_entity(&self, _level: mod_api::LevelSide, _event: &mut mod_api::BlockEntityEvent<'_>) -> Option<mod_api::Compound> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_entity", &payload);
        None
    }

    fn block_entity_update_tag(&self, _event: &mut mod_api::BlockEntityUpdateTagEvent<'_>) -> Option<mod_api::Compound> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_entity_update_tag", &payload);
        None
    }

    fn can_place_item(&self, _event: &mut mod_api::CanPlaceItemEvent<'_>) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_place_item", &payload);
        None
    }

    fn can_take_item_through_face(&self, _host: &dyn mod_api::Host, _event: &mut mod_api::CanTakeItemThroughFaceEvent<'_>) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_take_item_through_face", &payload);
        None
    }
}

// Block hooks are served by DustBlockPart; this part answers block-entity hooks only,
// so it subscribes to no block hook (supertrait satisfied for BlockEntityPart).
impl BlockPart for DustBlockEntityPart {
    fn block_subscribed(&self) -> &'static [Option<mod_api::HookId>] {
        &[]
    }
}

pub struct DustItemPart { pub id: String }
#[mod_api::sunrise_part]
impl ItemPart for DustItemPart {
    fn item_subscribed(&self) -> &'static [Option<mod_api::HookId>] {
        &[]
    }
    fn apply_enchantments(&self, _host: &dyn Host, _event: &mut ApplyEnchantmentsEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("apply_enchantments", &payload);
    }
    fn can_continue_using(&self, _host: &dyn Host, _event: &mut CanContinueUsingEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_continue_using", &payload);
    }
    fn can_equip(&self, _host: &dyn Host, _event: &mut CanEquipEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_equip", &payload);
    }
    fn can_fit_inside_container_items(&self, _context: &dyn LoopContext, _event: &mut CanFitInsideContainerItemsEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_fit_inside_container_items", &payload);
    }
    fn can_grindstone_repair(&self, _context: &dyn LoopContext, _event: &mut CanGrindstoneRepairEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_grindstone_repair", &payload);
    }
    fn can_perform_action(&self, _context: &ItemAbilityContext<'_>, _event: &mut CanPerformActionEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_perform_action", &payload);
    }
    fn contained_fluid(&self, _host: &dyn ClientHost, _event: &mut ContainedFluidEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("contained_fluid", &payload);
    }
    fn crafting_remainder(&self, _host: &dyn Host, _event: &mut CraftingRemainderEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("crafting_remainder", &payload);
    }
    fn creator_mod_id(&self, _host: &dyn Host, _event: &mut CreatorModIdEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("creator_mod_id", &payload);
    }
    fn damage_item(&self, _host: &mut dyn ServerHost, _event: &mut DamageItemEvent<'_>) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("damage_item", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn highlight_tip(&self, _host: &dyn ClientHost, _event: &mut HighlightTipEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("highlight_tip", &payload);
    }
    fn hurt_enemy(&self, _host: &mut dyn ServerHost, _event: &mut HurtEnemyEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("hurt_enemy", &payload);
    }
    fn inventory_tick(&self, _host: &mut dyn ServerHost, _event: &mut InventoryTickEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("inventory_tick", &payload);
    }
    fn is_combine_repairable(&self, _context: &dyn LoopContext, _event: &mut IsCombineRepairableEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_combine_repairable", &payload);
    }
    fn is_not_replaceable_by_pick_action(&self, _host: &dyn Host, _event: &mut IsNotReplaceableByPickActionEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_not_replaceable_by_pick_action", &payload);
    }
    fn is_piglin_currency(&self, _host: &dyn Host, _event: &mut IsPiglinCurrencyEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_piglin_currency", &payload);
    }
    fn is_primary_item_for(&self, _host: &dyn Host, _event: &mut IsPrimaryItemForEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_primary_item_for", &payload);
    }
    fn item_bar(&self, _host: &dyn ClientHost, _event: &mut ItemBarEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("item_bar", &payload);
    }
    fn item_decorations(&self, _host: &dyn ClientHost, _event: &mut ItemDecorationsEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("item_decorations", &payload);
    }
    fn item_destroyed(&self, _host: &mut dyn ServerHost, _event: &mut ItemDestroyedEvent<'_, '_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("item_destroyed", &payload);
    }
    fn item_name(&self, _context: &dyn LoopContext, _event: &mut ItemNameEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("item_name", &payload);
    }
    fn item_stacked_on_other(&self, _host: HostSide, _event: &mut ItemStackedOnOtherEvent<'_, '_>) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("item_stacked_on_other", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn makes_piglins_neutral(&self, _host: &dyn Host, _event: &mut MakesPiglinsNeutralEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("makes_piglins_neutral", &payload);
    }
    fn on_block_placed_by(&self, _host: &mut dyn ServerHost, _event: &mut OnBlockPlacedByEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_block_placed_by", &payload);
    }
    fn on_dropped_by_player(&self, _host: &dyn Host, _event: &mut OnDroppedByPlayerEvent<'_>) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("on_dropped_by_player", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn on_entity_item_update(&self, _event: &mut OnEntityItemUpdateEvent<'_>) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("on_entity_item_update", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn on_entity_swing(&self, _host: HostSide, _event: &mut OnEntitySwingEvent<'_>) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("on_entity_swing", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn on_left_click_entity(&self, _host: &mut dyn ServerHost, _event: &mut OnLeftClickEntityEvent<'_>) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("on_left_click_entity", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn on_stop_using(&self, _host: HostSide, _event: &mut OnStopUsingEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_stop_using", &payload);
    }
    fn on_use_tick(&self, _host: HostSide, _event: &mut OnUseTickEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_use_tick", &payload);
    }
    fn release_using(&self, _host: HostSide, _event: &mut ReleaseUsingEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("release_using", &payload);
    }
    fn should_cause_block_break_reset(&self, _host: &dyn ClientHost, _event: &mut ShouldCauseBlockBreakResetEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("should_cause_block_break_reset", &payload);
    }
    fn should_cause_reequip_animation(&self, _host: &dyn ClientHost, _event: &mut ShouldCauseReequipAnimationEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("should_cause_reequip_animation", &payload);
    }
    fn tooltip(&self, _host: &dyn ClientHost, _event: &mut TooltipEvent<'_, '_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("tooltip", &payload);
    }
    fn use_animation(&self, _host: &dyn Host, _event: &mut UseAnimationEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("use_animation", &payload);
    }
    fn use_duration(&self, _host: &dyn Host, _event: &mut UseDurationEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("use_duration", &payload);
    }
    fn xp_repair_ratio(&self, _host: &dyn Host, _event: &mut XpRepairRatioEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("xp_repair_ratio", &payload);
    }

    fn dispense_item(&self, _host: &mut dyn mod_api::ServerHost, _event: &mut mod_api::DispenseItemEvent<'_>) -> Option<mod_api::Dispensed> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("dispense_item", &payload);
        None
    }

    fn empty_contents(&self, _host: &mut dyn mod_api::ServerHost, _event: &mut mod_api::EmptyContentsEvent<'_>) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("empty_contents", &payload);
        None
    }

    fn held_item_tint(&self, _host: &dyn mod_api::ClientHost, _event: &mut mod_api::HeldItemTintEvent<'_>) -> Option<u32> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("held_item_tint", &payload);
        None
    }

    fn item_interact_mob(&self, _host: mod_api::HostSide, _event: &mut mod_api::ItemInteractMobEvent<'_>) -> Option<mod_api::InteractionResult> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("item_interact_mob", &payload);
        None
    }

    fn must_survive(&self, _level: mod_api::LevelSide, _event: &mut mod_api::MustSurviveEvent<'_>) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("must_survive", &payload);
        None
    }

    fn on_item_use_first(&self, _host: mod_api::HostSide, _event: &mut mod_api::OnItemUseFirstEvent<'_>) -> Option<mod_api::InteractionResult> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_item_use_first", &payload);
        None
    }

    fn placement_context(&self, _level: mod_api::LevelSide, _event: &mut mod_api::PlacementContextEvent<'_>) -> Option<Option<mod_api::PlacementContext>> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("placement_context", &payload);
        None
    }

    fn supports_enchantment(&self, _host: &dyn mod_api::Host, _event: &mut mod_api::SupportsEnchantmentEvent<'_>) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("supports_enchantment", &payload);
        None
    }

    fn tooltip_image(&self, _host: &dyn mod_api::ClientHost, _event: &mut mod_api::TooltipImageEvent<'_>) -> Option<mod_api::TooltipComponent> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("tooltip_image", &payload);
        None
    }

    fn use_item(&self, _host: mod_api::HostSide, _event: &mut mod_api::UseItemEvent<'_>) -> Option<mod_api::InteractionResult> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("use_item", &payload);
        None
    }

    fn use_on(&self, _host: mod_api::HostSide, _event: &mut mod_api::UseOnEvent<'_>) -> Option<mod_api::InteractionResult> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("use_on", &payload);
        None
    }
}

pub struct DustBlockPart { pub id: String }
#[mod_api::sunrise_part]
impl BlockPart for DustBlockPart {
    fn block_subscribed(&self) -> &'static [Option<mod_api::HookId>] {
        &[]
    }
    fn add_destroy_effects(&self, _host: &mut dyn ClientHost, _event: &mut AddDestroyEffectsEvent<'_>) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("add_destroy_effects", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn add_hit_effects(&self, _host: &mut dyn ClientHost, _event: &mut AddHitEffectsEvent<'_>) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("add_hit_effects", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn affect_neighbors_after_removal(&self, _level: &dyn LevelHost, _event: &mut AffectNeighborsAfterRemovalEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("affect_neighbors_after_removal", &payload);
    }
    fn analog_output(&self, _level: &mut dyn LevelRandomHost, _event: &mut AnalogOutputEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("analog_output", &payload);
    }
    fn animate_tick(&self, _host: &mut dyn ClientHost, _event: &mut AnimateTickEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("animate_tick", &payload);
    }
    fn beacon_color_multiplier(&self, _host: &dyn Host, _event: &mut BeaconColorMultiplierEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("beacon_color_multiplier", &payload);
    }
    fn block_jump_factor(&self, _context: &dyn LoopContext, _event: &mut BlockJumpFactorEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_jump_factor", &payload);
    }
    fn block_render_visibility(&self, _host: &dyn ClientHost, _event: &mut BlockRenderVisibilityEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_render_visibility", &payload);
    }
    fn block_signal(&self, _level: &dyn LevelHost, _event: &mut BlockSignalEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_signal", &payload);
    }
    fn block_speed_factor(&self, _context: &dyn LoopContext, _event: &mut BlockSpeedFactorEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_speed_factor", &payload);
    }
    fn bounce_on(&self, _level: &mut dyn LevelRandomHost, _event: &mut BounceOnEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("bounce_on", &payload);
    }
    fn bounce_restitution(&self, _level: LevelSide, _event: &mut BounceRestitutionEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("bounce_restitution", &payload);
    }
    fn break_progress_positions(&self, _host: &mut dyn ClientHost, _event: &mut BreakProgressPositionsEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("break_progress_positions", &payload);
    }
    fn can_harvest_block(&self, _host: HostSide, _event: &mut CanHarvestBlockEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_harvest_block", &payload);
    }
    fn can_stick_to(&self, _level: &dyn LevelHost, _event: &mut CanStickToEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_stick_to", &payload);
    }
    fn collision_shape(&self, _context: &dyn LoopContext, _event: &mut CollisionShapeEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("collision_shape", &payload);
    }
    fn connects_to(&self, _level: &dyn LevelHost, _event: &mut ConnectsToEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("connects_to", &payload);
    }
    fn contents_changed(&self, _host: &mut dyn ServerHost, _event: &mut ContentsChangedEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("contents_changed", &payload);
    }
    fn enchant_power_bonus(&self, _host: &dyn Host, _event: &mut EnchantPowerBonusEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("enchant_power_bonus", &payload);
    }
    fn entity_inside(&self, _level: &mut dyn LevelRandomHost, _event: &mut EntityInsideEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("entity_inside", &payload);
    }
    fn fall_on(&self, _level: &mut dyn LevelRandomHost, _event: &mut FallOnEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("fall_on", &payload);
    }
    fn falling_tick(&self, _host: &mut dyn ServerHost, _event: &mut FallingTickEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("falling_tick", &payload);
    }
    fn friction(&self, _level: LevelSide, _event: &mut FrictionEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("friction", &payload);
    }
    fn has_analog_output(&self, _level: &dyn LevelHost, _event: &mut HasAnalogOutputEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("has_analog_output", &payload);
    }
    fn is_bonemeal_success(&self, _level: &mut dyn LevelRandomHost, _event: &mut IsBonemealSuccessEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_bonemeal_success", &payload);
    }
    fn is_fertile(&self, _level: &dyn LevelHost, _event: &mut IsFertileEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_fertile", &payload);
    }
    fn is_ladder(&self, _context: &dyn LoopContext, _event: &mut IsLadderEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_ladder", &payload);
    }
    fn is_pathfindable(&self, _host: &dyn Host, _event: &mut IsPathfindableEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_pathfindable", &payload);
    }
    fn is_scaffolding(&self, _context: &dyn LoopContext, _event: &mut IsScaffoldingEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_scaffolding", &payload);
    }
    fn is_signal_source(&self, _level: &dyn LevelHost, _event: &mut IsSignalSourceEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_signal_source", &payload);
    }
    fn is_slime_block(&self, _level: &dyn LevelHost, _event: &mut IsSlimeBlockEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_slime_block", &payload);
    }
    fn is_sticky_block(&self, _level: &dyn LevelHost, _event: &mut IsStickyBlockEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_sticky_block", &payload);
    }
    fn item_after_vertical_collision(&self, _host: HostSide, _event: &mut ItemAfterVerticalCollisionEvent<'_>) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("item_after_vertical_collision", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn makes_open_trapdoor_above_climbable(&self, _context: &dyn LoopContext, _event: &mut MakesOpenTrapdoorAboveClimbableEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("makes_open_trapdoor_above_climbable", &payload);
    }
    fn map_color(&self, _host: &dyn Host, _event: &mut MapColorEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("map_color", &payload);
    }
    fn minecart_pass(&self, _host: &mut dyn ServerHost, _event: &mut MinecartPassEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("minecart_pass", &payload);
    }
    fn mirror(&self, _context: &dyn WorldgenHost, _event: &mut MirrorEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("mirror", &payload);
    }
    fn neighbor_changed(&self, _level: &mut dyn LevelWriteHost, _event: &mut NeighborChangedEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("neighbor_changed", &payload);
    }
    fn on_block_exploded(&self, _host: &mut dyn ServerHost, _event: &mut OnBlockExplodedEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_block_exploded", &payload);
    }
    fn on_block_state_change(&self, _level: LevelSide, _event: &mut OnBlockStateChangeEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_block_state_change", &payload);
    }
    fn on_caught_fire(&self, _level: &mut dyn LevelWriteHost, _event: &mut OnCaughtFireEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_caught_fire", &payload);
    }
    fn on_destroyed_by_push_reaction(&self, _level: &mut dyn LevelWriteHost, _event: &mut OnDestroyedByPushReactionEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_destroyed_by_push_reaction", &payload);
    }
    fn on_neighbor_change(&self, _level: &dyn LevelHost, _event: &mut OnNeighborChangeEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_neighbor_change", &payload);
    }
    fn on_place(&self, _level: &mut dyn LevelWriteHost, _event: &mut OnPlaceEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_place", &payload);
    }
    fn perform_bonemeal(&self, _level: &mut dyn LevelWriteHost, _event: &mut PerformBonemealEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("perform_bonemeal", &payload);
    }
    fn play_break_sound(&self, _host: &mut dyn ClientHost, _event: &mut PlayBreakSoundEvent) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("play_break_sound", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn play_hit_sound(&self, _host: &mut dyn ClientHost, _event: &mut PlayHitSoundEvent) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("play_hit_sound", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn rail_can_make_slopes(&self, _level: &dyn LevelHost, _event: &mut RailCanMakeSlopesEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("rail_can_make_slopes", &payload);
    }
    fn rail_direction(&self, _level: LevelSide, _event: &mut RailDirectionEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("rail_direction", &payload);
    }
    fn rail_flexible(&self, _level: &dyn LevelHost, _event: &mut RailFlexibleEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("rail_flexible", &payload);
    }
    fn rail_valid_shape(&self, _level: &dyn LevelHost, _event: &mut RailValidShapeEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("rail_valid_shape", &payload);
    }
    fn random_tick(&self, _level: &mut dyn LevelWriteHost, _event: &mut RandomTickEvent) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("random_tick", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn respawn_position(&self, _host: &dyn Host, _event: &mut RespawnPositionEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("respawn_position", &payload);
    }
    fn rotate(&self, _context: &dyn WorldgenHost, _event: &mut RotateEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("rotate", &payload);
    }
    fn set_placed_by(&self, _host: &mut dyn ServerHost, _event: &mut SetPlacedByEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("set_placed_by", &payload);
    }
    fn should_check_weak_power(&self, _level: &dyn LevelHost, _event: &mut ShouldCheckWeakPowerEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("should_check_weak_power", &payload);
    }
    fn should_display_fluid_overlay(&self, _host: &dyn ClientHost, _event: &mut ShouldDisplayFluidOverlayEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("should_display_fluid_overlay", &payload);
    }
    fn should_hide_adjacent_fluid_face(&self, _host: &dyn ClientHost, _event: &mut ShouldHideAdjacentFluidFaceEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("should_hide_adjacent_fluid_face", &payload);
    }
    fn should_redstone_wire_connect_to(&self, _level: &dyn LevelHost, _event: &mut ShouldRedstoneWireConnectToEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("should_redstone_wire_connect_to", &payload);
    }
    fn sound_type(&self, _level: LevelSide, _event: &mut SoundTypeEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("sound_type", &payload);
    }
    fn state_at_viewpoint(&self, _host: &dyn ClientHost, _event: &mut StateAtViewpointEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("state_at_viewpoint", &payload);
    }
    fn step_on(&self, _level: LevelRandomSide, _event: &mut StepOnEvent<'_>) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("step_on", &payload);
    }
    fn tick_block(&self, _level: &mut dyn LevelWriteHost, _event: &mut TickBlockEvent) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("tick_block", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn tool_modified_state(&self, _host: &dyn Host, _event: &mut ToolModifiedStateEvent<'_>) -> Flow {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let (cont, _reply) = crate::jni::dispatch_hook_json("tool_modified_state", &payload);
        if cont { Flow::Continue } else { Flow::Cancel }
    }
    fn weak_changes(&self, _level: &dyn LevelHost, _event: &mut WeakChangesEvent) {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("weak_changes", &payload);
    }

    fn adjacent_block_path_type(&self, _host: &dyn mod_api::Host, _event: &mut mod_api::AdjacentBlockPathTypeEvent) -> Option<mod_api::PathType> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("adjacent_block_path_type", &payload);
        None
    }

    fn block_path_type(&self, _level: &dyn mod_api::LevelHost, _event: &mut mod_api::BlockPathTypeEvent) -> Option<mod_api::PathType> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("block_path_type", &payload);
        None
    }

    fn can_be_connected_to(&self, _level: &dyn mod_api::LevelHost, _event: &mut mod_api::CanBeConnectedToEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_be_connected_to", &payload);
        None
    }

    fn can_be_hydrated(&self, _level: &dyn mod_api::LevelHost, _event: &mut mod_api::CanBeHydratedEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_be_hydrated", &payload);
        None
    }

    fn can_drop_from_explosion(&self, _level: &dyn mod_api::LevelHost, _event: &mut mod_api::CanDropFromExplosionEvent<'_>) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_drop_from_explosion", &payload);
        None
    }

    fn can_entity_destroy(&self, _host: &dyn mod_api::Host, _event: &mut mod_api::CanEntityDestroyEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_entity_destroy", &payload);
        None
    }

    fn can_place_liquid(&self, _level: mod_api::LevelSide, _event: &mut mod_api::CanPlaceLiquidEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_place_liquid", &payload);
        None
    }

    fn can_survive(&self, _level: mod_api::LevelSide, _event: &mut mod_api::CanSurviveEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_survive", &payload);
        None
    }

    fn can_sustain_plant(&self, _level: mod_api::LevelSide, _event: &mut mod_api::CanSustainPlantEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("can_sustain_plant", &payload);
        None
    }

    fn clone_item_stack(&self, _host: &dyn mod_api::Host, _event: &mut mod_api::CloneItemStackEvent<'_>) -> Option<mod_api::ItemStack> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("clone_item_stack", &payload);
        None
    }

    fn destroy_progress(&self, _host: mod_api::HostSide, _event: &mut mod_api::DestroyProgressEvent) -> Option<f32> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("destroy_progress", &payload);
        None
    }

    fn dispense_method(&self, _host: &mut dyn mod_api::ServerHost, _event: &mut mod_api::DispenseMethodEvent<'_>) -> Option<mod_api::Dispensed> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("dispense_method", &payload);
        None
    }

    fn exp_drop(&self, _level: &dyn mod_api::LevelHost, _event: &mut mod_api::ExpDropEvent<'_>) -> Option<i32> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("exp_drop", &payload);
        None
    }

    fn explosion_resistance(&self, _level: &dyn mod_api::LevelHost, _event: &mut mod_api::ExplosionResistanceEvent<'_>) -> Option<f32> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("explosion_resistance", &payload);
        None
    }

    fn fence_gate_in_wall(&self, _level: mod_api::LevelSide, _event: &mut mod_api::FenceGateInWallEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("fence_gate_in_wall", &payload);
        None
    }

    fn fire_odds(&self, _level: mod_api::LevelSide, _event: &mut mod_api::FireOddsEvent) -> Option<(i32, i32)> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("fire_odds", &payload);
        None
    }

    fn ignited_by_lava(&self, _level: &dyn mod_api::LevelHost, _event: &mut mod_api::IgnitedByLavaEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("ignited_by_lava", &payload);
        None
    }

    fn is_fire_source(&self, _level: &dyn mod_api::LevelHost, _event: &mut mod_api::IsFireSourceEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_fire_source", &payload);
        None
    }

    fn is_possible_to_respawn_in(&self, _host: &dyn mod_api::Host, _event: &mut mod_api::IsPossibleToRespawnInEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_possible_to_respawn_in", &payload);
        None
    }

    fn is_valid_bonemeal_target(&self, _level: mod_api::LevelSide, _event: &mut mod_api::IsValidBonemealTargetEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("is_valid_bonemeal_target", &payload);
        None
    }

    fn light_emission(&self, _host: &dyn mod_api::Host, _event: &mut mod_api::LightEmissionEvent) -> Option<u8> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("light_emission", &payload);
        None
    }

    fn may_place_on(&self, _level: mod_api::LevelSide, _event: &mut mod_api::MayPlaceOnEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("may_place_on", &payload);
        None
    }

    fn on_destroyed_by_player(&self, _host: &mut dyn mod_api::ServerHost, _event: &mut mod_api::OnDestroyedByPlayerEvent<'_>) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_destroyed_by_player", &payload);
        None
    }

    fn on_tree_grow(&self, _context: &dyn mod_api::WorldgenHost, _event: &mut mod_api::OnTreeGrowEvent<'_>) -> Option<Option<mod_api::BlockState>> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("on_tree_grow", &payload);
        None
    }

    fn piston_carries_block_entity(&self, _level: mod_api::LevelSide, _event: &mut mod_api::PistonCarriesBlockEntityEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("piston_carries_block_entity", &payload);
        None
    }

    fn piston_push_reaction(&self, _event: &mut mod_api::PistonPushReactionEvent) -> Option<mod_api::PushReaction> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("piston_push_reaction", &payload);
        None
    }

    fn place_liquid(&self, _level: &mut dyn mod_api::LevelWriteHost, _event: &mut mod_api::PlaceLiquidEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("place_liquid", &payload);
        None
    }

    fn remove_block(&self, _level: &dyn mod_api::LevelHost, _event: &mut mod_api::RemoveBlockEvent) -> Option<mod_api::BlockState> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("remove_block", &payload);
        None
    }

    fn smoke_source(&self, _level: mod_api::LevelSide, _event: &mut mod_api::SmokeSourceEvent) -> Option<bool> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("smoke_source", &payload);
        None
    }

    fn state_for_placement(&self, _level: mod_api::LevelSide, _event: &mut mod_api::StateForPlacementEvent<'_>) -> Option<Option<mod_api::BlockState>> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("state_for_placement", &payload);
        None
    }

    fn update_shape(&self, _level: &mut dyn mod_api::LevelTicksHost, _event: &mut mod_api::UpdateShapeEvent) -> Option<mod_api::BlockState> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("update_shape", &payload);
        None
    }

    fn use_item_on(&self, _host: mod_api::HostSide, _event: &mut mod_api::UseItemOnEvent<'_>) -> Option<mod_api::InteractionResult> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("use_item_on", &payload);
        None
    }

    fn use_without_item(&self, _host: mod_api::HostSide, _event: &mut mod_api::UseWithoutItemEvent<'_>) -> Option<mod_api::InteractionResult> {
        let payload = format!(r#"{{"part":"{}"}}"#, self.id);
        let _ = crate::jni::dispatch_hook_json("use_without_item", &payload);
        None
    }
}
