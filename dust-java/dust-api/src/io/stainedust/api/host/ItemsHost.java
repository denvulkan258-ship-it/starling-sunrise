package io.stainedust.api.host;

/**
 * Sunrise host area interface: ItemsHost (20 methods).
 */
public interface ItemsHost {
    /** Side: both | Area: items | Rust: {@code fn enchantments(&self) -> Vec<EnchantmentInfo>;} */
    Object enchantments(Object... args);

    /** Side: both | Area: items | Rust: {@code fn enchantment_min_cost(&self, id: &str, level: u32) -> Option<i32>;} */
    Object enchantment_min_cost(Object... args);

    /** Side: both | Area: items | Rust: {@code fn enchantment_supports(&self, id: &str, item: ItemKey) -> bool;} */
    Object enchantment_supports(Object... args);

    /** Side: both | Area: items | Rust: {@code fn max_stack_size(&self, item: ItemKey) -> Option<u32>;} */
    Object max_stack_size(Object... args);

    /** Side: both | Area: items | Rust: {@code fn max_damage(&self, item: ItemKey) -> Option<u32>;} */
    Object max_damage(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_key(&self, id: &Identifier) -> Option<ItemKey>;} */
    Object item_key(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_default_component(&self, item: ItemKey, component: &str) -> Option<Tag>;} */
    Object item_default_component(Object... args);

    /** Side: both | Area: items | Rust: {@code fn hover_name(&self, stack: &ItemStack) -> Result<Text, TextFormError>;} */
    Object hover_name(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_burn_time(&self, item: ItemKey) -> Option<i32>;} */
    Object item_burn_time(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_compost_chance(&self, item: ItemKey) -> Option<f32>;} */
    Object item_compost_chance(Object... args);

    /** Side: both | Area: items | Rust: {@code fn enchantments_compatible(&self, a: &str, b: &str) -> bool;} */
    Object enchantments_compatible(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_abilities(&self) -> Vec<String>;} */
    Object item_abilities(Object... args);

    /** Side: both | Area: items | Rust: {@code fn entity_type_in_tag(&self, entity_type: &str, tag: &str) -> bool;} */
    Object entity_type_in_tag(Object... args);

    /** Side: both | Area: items | Rust: {@code fn entity_type_default_attribute(&self, entity_type: &str, attribute: &str) -> Option<f64>;} */
    Object entity_type_default_attribute(Object... args);

    /** Side: both | Area: items | Rust: {@code fn entity_type_dimensions(&self, entity_type: &str) -> Option<EntityTypeDimensions>;} */
    Object entity_type_dimensions(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_from_snbt(&self, snbt: &str) -> Option<ItemStack>;} */
    Object item_from_snbt(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_to_json(&self, stack: Option<&ItemStack>) -> Result<String, ItemJsonError>;} */
    Object item_to_json(Object... args);

    /** Side: both | Area: items | Rust: {@code fn item_from_json(&self, json: &str) -> Result<Option<ItemStack>, ItemJsonError>;} */
    Object item_from_json(Object... args);

    /** Side: both | Area: items | Rust: {@code fn creative_tabs( &mut self, permissions: CreativeTabPermissions, ) -> Result<std::sync::Arc<CreativeModeTabs>, CreativeTabReadError>;} */
    Object creative_tabs(Object... args);

    /** Side: both | Area: items | Rust: {@code fn built_creative_tabs( &self, ) -> Result<Option<std::sync::Arc<CreativeModeTabs>>, CreativeTabReadError>;} */
    Object built_creative_tabs(Object... args);
}
