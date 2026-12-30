package io.stainedust.api.host;

/**
 * Sunrise host area interface: ServicesServerHost (6 methods).
 */
public interface ServicesServerHost {
    /** Side: server | Area: services | Rust: {@code fn commands(&mut self) -> &mut dyn Commands;} */
    Object commands(Object... args);

    /** Side: server | Area: services | Rust: {@code fn levels(&self) -> &dyn Levels;} */
    Object levels(Object... args);

    /** Side: server | Area: services | Rust: {@code fn messages(&self) -> &dyn Messages;} */
    Object messages(Object... args);

    /** Side: server | Area: services | Rust: {@code fn players(&self) -> &dyn Players;} */
    Object players(Object... args);

    /** Side: server | Area: services | Rust: {@code fn profiles(&self) -> &dyn Profiles;} */
    Object profiles(Object... args);

    /** Side: server | Area: services | Rust: {@code fn runtime_levels(&mut self) -> &mut dyn RuntimeLevels;} */
    Object runtime_levels(Object... args);
}
