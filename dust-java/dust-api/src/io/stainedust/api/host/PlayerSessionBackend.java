package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerSessionBackend (22 methods).
 */
public interface PlayerSessionBackend {
    /** Side: server | Area: player_session | Rust: {@code fn player_address(&self, player: PlayerRef) -> Option<&str>;} */
    Object player_address(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_virtual_host(&self, player: PlayerRef) -> Option<&VirtualHost>;} */
    Object player_virtual_host(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_name(&self, player: PlayerRef) -> Option<&str>;} */
    Object player_name(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_profile(&self, player: PlayerRef) -> Option<GameProfile<'_>>;} */
    Object player_profile(Object... args);

    /** Side: both | Area: player_session | Rust: {@code fn player_permission_level(&self, player: PlayerRef) -> Option<u8>;} */
    Object player_permission_level(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_is_singleplayer_owner(&self, player: PlayerRef) -> bool;} */
    Object player_is_singleplayer_owner(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_text_filtering(&self, player: PlayerRef) -> Option<bool>;} */
    Object player_text_filtering(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_language(&self, player: PlayerRef) -> Option<&str>;} */
    Object player_language(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_persistent_data(&self, player: PlayerRef) -> Option<&Compound>;} */
    Object player_persistent_data(Object... args);

    /** Side: both | Area: player_session | Rust: {@code fn player_client_brand(&self, player: PlayerRef) -> Option<&str>;} */
    Object player_client_brand(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_connection_type(&self, player: PlayerRef) -> Option<ConnectionType>;} */
    Object player_connection_type(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_announced_channels(&self, player: PlayerRef) -> Option<Arc<[String]>>;} */
    Object player_announced_channels(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_sees(&self, viewer: PlayerRef, target: PlayerRef) -> Result<bool, PlayerWorldRefusal>; /// Side: server. /// The ping the Tab list shows, in milliseconds (`ServerCommonPacketListenerImpl.latency`: /// keep-alive round trips averaged three parts old to one part new). 0 until the first /// keep-alive answer, for a fake player and for an acting player with no known connection. /// Refuses with `PlayerWorldRefusal`: `Client`, and `Stale` for a handle that no longer /// identifies a player. fn player_latency(&self, player: PlayerRef) -> Result<i32, PlayerWorldRefusal>;} */
    Object player_sees(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_hidden(&self, player: PlayerRef) -> Result<Option<u8>, PlayerWorldRefusal>;} */
    Object player_hidden(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_nickname(&self, player: PlayerRef) -> Result<Option<&str>, PlayerWorldRefusal>;} */
    Object player_nickname(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_post_effects(&self, player: PlayerRef) -> Result<Vec<Identifier>, PlayerWorldRefusal>; } /// The handles' writes of the `player_session` area, implemented by the game and reached through [`BackendMut`]. // hidden: a handle's backend, reached through `Backend`; mods call the handle, never this trait #[doc(hidden)] #[sunrise_mod_api_macros::host_area] pub trait PlayerSessionBackendMut { /// Side: server. /// Queues a play ping with the signed 32-bit `id` for this player's current connection. /// Success means the packet was admitted to the outbound queue (or the current transaction's /// batch), not that it was delivered or answered. An unmodded client echoes the ID in a play /// pong, observable in `player_pong`. This is separate from keep-alive and does not measure /// or change the player's latency. /// Refuses with [`PlayerPingRefusal`] if the handle is stale, the player has no open play /// connection, or the send cannot be queued. fn player_send_ping(&mut self, player: PlayerRef, id: i32) -> Result<(), PlayerPingRefusal>;} */
    Object player_post_effects(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_disconnect(&mut self, player: PlayerRef, reason: Text) -> Result<bool, TextFormError>; /// Side: server. /// Shows `nickname` in place of that player's name in chat (their /// messages, `/me`, `/msg`) and in the Tab list; None shows their name /// again. Hovering the shown name gives the real one, which stays in the /// log, commands, selectors and the server's events. Kept until a mod /// sets it again or the server stops (also if they leave and come back). /// Plain text: the mod checks it (its length, other players' names). False when the server list is unavailable, /// the handle is stale or the player isn't online. fn player_set_nickname(&mut self, player: PlayerRef, nickname: Option<&str>) -> bool;} */
    Object player_disconnect(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_hide(&mut self, player: PlayerRef, level: Option<u8>) -> bool;} */
    Object player_hide(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_set_persistent_data_key( &mut self, player: PlayerRef, key: &JavaString, value: Option<&Tag>, ) -> Result<(), PlayerPersistentDataError>;} */
    Object player_set_persistent_data_key(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_add_post_effect( &mut self, player: PlayerRef, effect: &Identifier, ) -> Result<bool, PlayerWorldRefusal>;} */
    Object player_add_post_effect(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_remove_post_effect( &mut self, player: PlayerRef, effect: &Identifier, ) -> Result<bool, PlayerWorldRefusal>;} */
    Object player_remove_post_effect(Object... args);

    /** Side: server | Area: player_session | Rust: {@code fn player_clear_post_effects(&mut self, player: PlayerRef) -> Result<bool, PlayerWorldRefusal>;} */
    Object player_clear_post_effects(Object... args);
}
