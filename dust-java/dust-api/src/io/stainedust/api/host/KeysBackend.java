package io.stainedust.api.host;

/**
 * Sunrise host area interface: KeysBackend (16 methods).
 */
public interface KeysBackend {
    /** Side: both | Area: keys | Rust: {@code fn biome_view(&self, key: &BiomeKey) -> Result<BiomeView<'_>, BiomeKeyError>;} */
    Object biome_view(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn biome_view_id(&self, view: BiomeView<'_>) -> Result<&str, BiomeKeyError>;} */
    Object biome_view_id(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn registry_entry_key_slot(&self, entry: &RegistryEntry) -> Option<u32>;} */
    Object registry_entry_key_slot(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn game_event_key_id(&self, key: GameEventKey) -> Result<RegistryName, GameEventKeyError>;} */
    Object game_event_key_id(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn block_key_id(&self, key: BlockKey) -> Option<&str>;} */
    Object block_key_id(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn item_key_id(&self, key: ItemKey) -> Option<&str>;} */
    Object item_key_id(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn item_registry_id(&self, key: ItemKey) -> Option<u32>;} */
    Object item_registry_id(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn effect_key_id(&self, key: EffectKey) -> Option<&str>;} */
    Object effect_key_id(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn effect_category(&self, key: EffectKey) -> Option<EffectCategory>;} */
    Object effect_category(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn fluid_key_id(&self, key: FluidKey) -> Option<&str>;} */
    Object fluid_key_id(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn block_entity_type_key_id(&self, key: BlockEntityTypeKey) -> Option<&str>;} */
    Object block_entity_type_key_id(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn entity_type_key_id(&self, key: EntityTypeKey) -> Option<RegistryName>;} */
    Object entity_type_key_id(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn entity_type_category(&self, key: EntityTypeKey) -> Option<MobCategory>;} */
    Object entity_type_category(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn menu_key_id(&self, key: MenuKey) -> Option<RegistryName>;} */
    Object menu_key_id(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn enchantment_key_id(&self, key: EnchantmentKey) -> Option<RegistryName>;} */
    Object enchantment_key_id(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn profession_key_id(&self, key: &ProfessionKey) -> Result<&str, DataMapError>;} */
    Object profession_key_id(Object... args);
}
