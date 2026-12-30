package io.stainedust.api.host;

/**
 * Sunrise host area interface: MinecartsServerHost (1 methods).
 */
public interface MinecartsServerHost {
    /** Side: server | Area: minecarts | Rust: {@code fn minecart(&self, entity: EntityRef) -> Option<MinecartRef>;} */
    Object minecart(Object... args);
}
