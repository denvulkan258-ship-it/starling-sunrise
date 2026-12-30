package io.stainedust.api.host;

/**
 * Sunrise host area interface: Players (7 methods).
 */
public interface Players {
    /** Side: server | Area: services | Rust: {@code fn server_players(&self) -> Vec<PlayerRef>;} */
    Object server_players(Object... args);

    /** Side: server | Area: services | Rust: {@code fn player_by_name(&self, name: &str) -> Option<PlayerRef>;} */
    Object player_by_name(Object... args);

    /** Side: server | Area: services | Rust: {@code fn profile_by_uuid(&self, uuid: u128) -> Option<GameProfile<'_>>;} */
    Object profile_by_uuid(Object... args);

    /** Side: server | Area: services | Rust: {@code fn profile_by_name(&self, name: &str) -> Option<GameProfile<'_>>;} */
    Object profile_by_name(Object... args);

    /** Side: server | Area: services | Rust: {@code fn profile_permission_level(&self, uuid: u128, name: &str) -> PermissionLevel;} */
    Object profile_permission_level(Object... args);

    /** Side: server | Area: services | Rust: {@code fn acting_player(&self) -> Option<PlayerRef>;} */
    Object acting_player(Object... args);

    /** Side: server | Area: services | Rust: {@code fn singleplayer_profile(&self) -> Option<GameProfile<'_>>;} */
    Object singleplayer_profile(Object... args);
}
