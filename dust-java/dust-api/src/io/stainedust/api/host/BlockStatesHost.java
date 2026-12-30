package io.stainedust.api.host;

/**
 * Sunrise host area interface: BlockStatesHost (7 methods).
 */
public interface BlockStatesHost {
    /** Side: both | Area: block_states | Rust: {@code fn fluid_key(&self, id: &str) -> Option<FluidKey>;} */
    Object fluid_key(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_id(&self, name: &str) -> Option<BlockState>;} */
    Object block_state_id(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_string(&self, state: BlockState) -> Option<String>;} */
    Object block_state_string(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_state_default(&self, block: BlockKey) -> Option<BlockState>;} */
    Object block_state_default(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn item_crafting_remainder(&self, stack: &ItemStack) -> Option<ItemStack>;} */
    Object item_crafting_remainder(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn block_item(&self, block: BlockKey) -> Option<ItemKey>;} */
    Object block_item(Object... args);

    /** Side: both | Area: block_states | Rust: {@code fn item_block(&self, item: ItemKey) -> Option<BlockKey>;} */
    Object item_block(Object... args);
}
