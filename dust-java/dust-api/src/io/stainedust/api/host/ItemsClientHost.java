package io.stainedust.api.host;

/**
 * Sunrise host area interface: ItemsClientHost (2 methods).
 */
public interface ItemsClientHost {
    /** Side: client | Area: items | Rust: {@code fn creative_search_items(&mut self) -> Vec<ItemStack>;} */
    Object creative_search_items(Object... args);

    /** Side: client | Area: items | Rust: {@code fn potions(&self) -> Vec<PotionInfo>;} */
    Object potions(Object... args);
}
