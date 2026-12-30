package io.stainedust.api.host;

/**
 * Sunrise host area interface: ItemsBackend (36 methods).
 */
public interface ItemsBackend {
    /** Side: both | Area: items | Rust: {@code fn creative_stack_key(&self, stack: &ItemStack) -> Option<ItemStack>;} */
    Object creative_stack_key(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_resource_damageable(&self, stack: &ItemStack) -> bool;} */
    Object item_resource_damageable(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_resource_foil(&self, stack: &ItemStack) -> bool;} */
    Object item_resource_foil(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_resource_repairable(&self, stack: &ItemStack, material: ItemKey) -> bool;} */
    Object item_resource_repairable(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_resource_use_duration(&self, stack: &ItemStack) -> Option<i32>;} */
    Object item_resource_use_duration(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_stack_use_animation(&self, stack: &ItemStack) -> Option<UseAnimation>;} */
    Object item_stack_use_animation(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_resource_creator_mod_id(&self, stack: &ItemStack) -> Option<String>;} */
    Object item_resource_creator_mod_id(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_resource_bar(&self, stack: &ItemStack) -> Option<ItemBar>;} */
    Object item_resource_bar(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_resource_entity_attack_range( &self, stack: &ItemStack, attacker: LivingRef, ) -> Option<ItemAttackRange>;} */
    Object item_resource_entity_attack_range(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_resource_damage_source( &self, stack: &ItemStack, attacker: LivingRef, ) -> Option<ItemDamageSource>;} */
    Object item_resource_damage_source(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_resource_can_be_hurt_by( &self, stack: &ItemStack, source: &ItemDamageSource, ) -> Option<bool>;} */
    Object item_resource_can_be_hurt_by(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_resource_attack_damage_bonus( &self, stack: &ItemStack, attacker: LivingRef, target: EntityRef, base_damage: f32, ) -> Option<f32>;} */
    Object item_resource_attack_damage_bonus(Object... args);

    /** Side: server | Area: items | Rust: {@code fn item_resource_modify_knockback( &self, stack: &ItemStack, victim: EntityRef, damage_type: &str, direct: Option<EntityRef>, causing: Option<EntityRef>, base: f32, ) -> Option<f32>;} */
    Object item_resource_modify_knockback(Object... args);

    /** Side: client | Area: items | Rust: {@code fn item_resource_tooltip( &self, stack: &ItemStack, advanced: bool, creative: bool, ) -> Option<Vec<TooltipElement>>;} */
    Object item_resource_tooltip(Object... args);

    /** Side: server | Area: items | Rust: {@code fn container_size(&self, at: BlockSide) -> Option<usize>;} */
    Object container_size(Object... args);

    /** Side: server | Area: items | Rust: {@code fn lend_container_stack( &self, at: BlockSide, slot: usize, read: &mut dyn for<'a> FnMut(ItemStackView<'a>), );} */
    Object lend_container_stack(Object... args);

    /** Side: server | Area: items | Rust: {@code fn container_slot_backing(&self, at: BlockSide, slot: usize) -> Option<StorageSlot>;} */
    Object container_slot_backing(Object... args);

    /** Side: server | Area: items | Rust: {@code fn container_capacity(&self, at: BlockSide, slot: usize, stack: Option<&ItemStack>) -> u32;} */
    Object container_capacity(Object... args);

    /** Side: server | Area: items | Rust: {@code fn container_kind_amount(&self, at: BlockSide, resource: &ItemResource) -> Option<u64>;} */
    Object container_kind_amount(Object... args);

    /** Side: server | Area: items | Rust: {@code fn container_kind_space(&self, at: BlockSide, resource: &ItemResource) -> Option<u64>;} */
    Object container_kind_space(Object... args);

    /** Side: server | Area: items | Rust: {@code fn container_visit_entries( &self, at: BlockSide, visitor: &mut dyn FnMut(&ItemResource, u64) -> std::ops::ControlFlow<()>, ) -> Result<(), LevelReadError>;} */
    Object container_visit_entries(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_has_enchantment_effect(&self, stack: &ItemStack, effect: &str) -> bool;} */
    Object item_has_enchantment_effect(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_equippable_slot(&self, stack: &ItemStack) -> Option<String>;} */
    Object item_equippable_slot(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_container_slots(&self, stack: &ItemStack) -> Option<Vec<Option<ItemStack>>>;} */
    Object item_container_slots(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_container_insert( &self, stack: &ItemStack, item: &ItemStack, ) -> Option<(u32, ItemStack)>;} */
    Object item_container_insert(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_container_extract( &self, stack: &ItemStack, slot: usize, max: u32, ) -> Option<(Option<ItemStack>, ItemStack)>;} */
    Object item_container_extract(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_container_insert_slot( &self, stack: &ItemStack, slot: usize, item: &ItemStack, ) -> Option<(u32, ItemStack)>;} */
    Object item_container_insert_slot(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_container_capacity(&self, stack: &ItemStack, slot: usize, item: &ItemStack) -> u32;} */
    Object item_container_capacity(Object... args);

    /** Side: both | Area: items | Rust: {@code fn bundle_slots( &self, stack: &ItemStack, config: &BundleConfig, ) -> Result<Option<Vec<Option<ItemStack>>>, BundleReadError>;} */
    Object bundle_slots(Object... args);

    /** Side: both | Area: items | Rust: {@code fn bundle_capacity( &self, stack: &ItemStack, slot: usize, item: &ItemStack, config: &BundleConfig, ) -> Result<u32, BundleReadError>;} */
    Object bundle_capacity(Object... args);

    /** Side: both | Area: items | Rust: {@code fn bundle_insert_slot( &self, stack: &ItemStack, slot: usize, item: &ItemStack, config: &BundleConfig, ) -> Result<Option<(u32, ItemStack)>, BundleReadError>;} */
    Object bundle_insert_slot(Object... args);

    /** Side: both | Area: items | Rust: {@code fn bundle_extract( &self, stack: &ItemStack, slot: usize, max: u32, config: &BundleConfig, ) -> Result<Option<(Option<ItemStack>, ItemStack)>, BundleReadError>;} */
    Object bundle_extract(Object... args);

    /** Side: both | Area: items | Rust: {@code fn bundle_metrics( &self, stack: &ItemStack, config: &BundleConfig, ) -> Result<Option<BundleMetrics>, BundleReadError>;} */
    Object bundle_metrics(Object... args);

    /** Side: server | Area: items | Rust: {@code fn entity_container_size(&self, entity: u32) -> Option<usize>;} */
    Object entity_container_size(Object... args);

    /** Side: server | Area: items | Rust: {@code fn entity_automation_size(&self, entity: u32) -> Option<usize>;} */
    Object entity_automation_size(Object... args);

    /** Side: server | Area: items | Rust: {@code fn entity_equipment_size(&self, entity: u32) -> Option<usize>;} */
    Object entity_equipment_size(Object... args);
}
