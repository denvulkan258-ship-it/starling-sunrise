package io.stainedust.api.host;

/**
 * Sunrise host area interface: PlayerMessagesBackendMut (7 methods).
 */
public interface PlayerMessagesBackendMut {
    /** Side: server | Area: player_messages | Rust: {@code fn player_tell(&mut self, player: PlayerRef, line: Text) -> Result<bool, TextFormError>;} */
    Object player_tell(Object... args);

    /** Side: server | Area: player_messages | Rust: {@code fn player_action_bar(&mut self, player: PlayerRef, line: Text) -> Result<bool, TextFormError>;} */
    Object player_action_bar(Object... args);

    /** Side: server | Area: player_messages | Rust: {@code fn player_tab_list( &mut self, player: PlayerRef, header: &Text, footer: &Text, ) -> Result<bool, TextFormError>;} */
    Object player_tab_list(Object... args);

    /** Side: server | Area: player_messages | Rust: {@code fn player_set_sidebar( &mut self, player: PlayerRef, sidebar: Option<Sidebar>, ) -> Result<bool, TextFormError>;} */
    Object player_set_sidebar(Object... args);

    /** Side: server | Area: player_messages | Rust: {@code fn player_send_map(&mut self, player: PlayerRef, map_id: i32, colors: &[u8]) -> bool;} */
    Object player_send_map(Object... args);

    /** Side: server | Area: player_messages | Rust: {@code fn player_stop_sound( &mut self, player: PlayerRef, sound: Option<&str>, source: Option<SoundSource>, ) -> bool;} */
    Object player_stop_sound(Object... args);

    /** Side: server | Area: player_messages | Rust: {@code fn player_play_sound( &mut self, player: PlayerRef, sound: &str, source: SoundSource, volume: f32, pitch: f32, ) -> bool;} */
    Object player_play_sound(Object... args);
}
