package io.stainedust.api.host;

/**
 * Sunrise host area interface: KeysHost (13 methods).
 */
public interface KeysHost {
    /** Side: both | Area: keys | Rust: {@code fn biome(&self, id: &str) -> Result<BiomeView<'_>, BiomeKeyError>;} */
    Object biome(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn game_event_key(&self, id: &str) -> Option<GameEventKey>;} */
    Object game_event_key(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn block_key(&self, id: &str) -> Option<BlockKey>;} */
    Object block_key(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn effect_key(&self, id: &str) -> Option<EffectKey>;} */
    Object effect_key(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn registry_entry(&self, registry: &str, id: &str) -> Option<RegistryEntry>;} */
    Object registry_entry(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn visit_registry_entries( &self, registry: &str, visit: &mut dyn FnMut(&str) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, RegistryReadError>;} */
    Object visit_registry_entries(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn registry_entry_in_tag(&self, entry: &RegistryEntry, tag: &str) -> Option<bool>;} */
    Object registry_entry_in_tag(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn block_keys(&self) -> Vec<BlockKey>;} */
    Object block_keys(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn item_keys(&self) -> Vec<ItemKey>;} */
    Object item_keys(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn entity_type_keys(&self) -> Vec<EntityTypeKey>;} */
    Object entity_type_keys(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn menu_keys(&self) -> Vec<MenuKey>;} */
    Object menu_keys(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn enchantment_keys(&self) -> Vec<EnchantmentKey>;} */
    Object enchantment_keys(Object... args);

    /** Side: both | Area: keys | Rust: {@code fn registry_protocol_id(&self, registry: &Identifier, name: &Identifier) -> Option<i32>;} */
    Object registry_protocol_id(Object... args);
}
