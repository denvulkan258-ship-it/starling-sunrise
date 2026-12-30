package io.stainedust.api.host;

/**
 * Sunrise host area interface: TagsHost (1 methods).
 */
public interface TagsHost {
    /** Side: server | Area: tags | Rust: {@code fn tags(&self) -> &dyn Tags;} */
    Object tags(Object... args);
}
