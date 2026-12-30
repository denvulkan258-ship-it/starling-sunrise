package io.stainedust.api.host;

/**
 * Sunrise host area interface: LevelDatapacksBackendMut (1 methods).
 */
public interface LevelDatapacksBackendMut {
    /** Side: server | Area: level_datapacks | Rust: {@code fn level_roll_loot( &mut self, level: LevelRef, table: &str, origin: [f64; 3], tool: Option<&ItemStack>, entity: Option<EntityRef>, ) -> Result<Option<Vec<ItemStack>>, StackWriteError>;} */
    Object level_roll_loot(Object... args);
}
