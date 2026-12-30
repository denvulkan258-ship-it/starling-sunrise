package io.stainedust.api.host;

/**
 * Sunrise host area interface: ConfigurationTasksServerHost (2 methods).
 */
public interface ConfigurationTasksServerHost {
    /** Side: server | Area: configuration_tasks | Rust: {@code fn configuration_has_channel( &self, connection: ConfigurationConnection, channel: &PayloadId, ) -> bool;} */
    Object configuration_has_channel(Object... args);

    /** Side: server | Area: configuration_tasks | Rust: {@code fn configuration_send_payload( &mut self, connection: ConfigurationConnection, channel: &PayloadId, bytes: PayloadBytes, ) -> Result<(), ConfigurationTaskError>;} */
    Object configuration_send_payload(Object... args);
}
