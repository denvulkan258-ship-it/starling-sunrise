package io.stainedust.api.host;

/**
 * Sunrise host area interface: NetworkClientHost (14 methods).
 */
public interface NetworkClientHost {
    /** Side: client | Area: network | Rust: {@code fn open_chat(&mut self, text: &str) -> Result<(), String>;} */
    Object open_chat(Object... args);

    /** Side: client | Area: network | Rust: {@code fn chat_line(&mut self, line: Text) -> Result<(), TextFormError>;} */
    Object chat_line(Object... args);

    /** Side: client | Area: network | Rust: {@code fn chat_line_tagged(&mut self, tag: &str, line: Text) -> Result<(), TextFormError>;} */
    Object chat_line_tagged(Object... args);

    /** Side: client | Area: network | Rust: {@code fn chat_remove_tagged(&mut self, tag: &str) -> usize;} */
    Object chat_remove_tagged(Object... args);

    /** Side: client | Area: network | Rust: {@code fn chat_history_limit(&self) -> u32;} */
    Object chat_history_limit(Object... args);

    /** Side: client | Area: network | Rust: {@code fn set_chat_history_limit(&mut self, limit: u32);} */
    Object set_chat_history_limit(Object... args);

    /** Side: client | Area: network | Rust: {@code fn send_chat(&mut self, message: &str) -> Result<(), String>;} */
    Object send_chat(Object... args);

    /** Side: client | Area: network | Rust: {@code fn build_play_packet( &self, request: &PlayPacketRequest, ) -> Result<ServerboundPlayPacket, PacketBuildError>;} */
    Object build_play_packet(Object... args);

    /** Side: client | Area: network | Rust: {@code fn container_click( &self, request: &ContainerClickRequest, ) -> Result<ServerboundPlayPacket, PacketBuildError>;} */
    Object container_click(Object... args);

    /** Side: client | Area: network | Rust: {@code fn send_packet(&mut self, packet: ServerboundPlayPacket) -> Result<(), SendPacketError>;} */
    Object send_packet(Object... args);

    /** Side: client | Area: network | Rust: {@code fn hold_packets(&mut self) -> Result<HoldId, HoldError>;} */
    Object hold_packets(Object... args);

    /** Side: client | Area: network | Rust: {@code fn release_held(&mut self, hold: HoldId) -> Result<usize, HoldError>;} */
    Object release_held(Object... args);

    /** Side: client | Area: network | Rust: {@code fn drop_held(&mut self, hold: HoldId) -> Result<(), HoldError>;} */
    Object drop_held(Object... args);

    /** Side: client | Area: network | Rust: {@code fn disconnect(&mut self, reason: Option<Text>) -> Result<(), DisconnectError>;} */
    Object disconnect(Object... args);
}
