package io.stainedust.api.host;

/**
 * Sunrise host area interface: ClientSession (10 methods).
 */
public interface ClientSession {
    /** Side: client | Area: services | Rust: {@code fn client_server(&self) -> Option<ClientServer<'_>>;} */
    Object client_server(Object... args);

    /** Side: client | Area: services | Rust: {@code fn client_language(&self) -> Option<Arc<str>>;} */
    Object client_language(Object... args);

    /** Side: client | Area: services | Rust: {@code fn client_latency(&self) -> Option<u32>;} */
    Object client_latency(Object... args);

    /** Side: client | Area: services | Rust: {@code fn client_tab_list(&self) -> Result<Option<&dyn ClientTabList>, ClientSessionReadError>;} */
    Object client_tab_list(Object... args);

    /** Side: client | Area: services | Rust: {@code fn client_waypoints(&self) -> Option<ClientWaypoints>;} */
    Object client_waypoints(Object... args);

    /** Side: client | Area: services | Rust: {@code fn client_player_skins(&self) -> Option<ClientPlayerSkins>;} */
    Object client_player_skins(Object... args);

    /** Side: server | Area: services | Rust: {@code fn client_fishing_hook(&self) -> Option<ClientFishingHook>;} */
    Object client_fishing_hook(Object... args);

    /** Side: client | Area: services | Rust: {@code fn client_frame_stats(&self) -> Option<ClientFrameStats>;} */
    Object client_frame_stats(Object... args);

    /** Side: client | Area: services | Rust: {@code fn client_titles(&self) -> Result<Option<ClientTitles>, ClientSessionReadError>;} */
    Object client_titles(Object... args);

    /** Side: client | Area: services | Rust: {@code fn client_boss_bars(&self) -> Result<Option<Vec<ClientBossBarEntry>>, ClientSessionReadError>;} */
    Object client_boss_bars(Object... args);
}
