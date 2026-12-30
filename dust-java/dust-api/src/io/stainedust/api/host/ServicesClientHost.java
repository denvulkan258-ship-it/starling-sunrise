package io.stainedust.api.host;

/**
 * Sunrise host area interface: ServicesClientHost (5 methods).
 */
public interface ServicesClientHost {
    /** Side: server | Area: services | Rust: {@code fn client_executor(&self) -> Option<ClientExecutor>;} */
    Object client_executor(Object... args);

    /** Side: server | Area: services | Rust: {@code fn request_client_quit(&self) -> bool;} */
    Object request_client_quit(Object... args);

    /** Side: server | Area: services | Rust: {@code fn instance_groups(&self) -> &dyn InstanceGroups;} */
    Object instance_groups(Object... args);

    /** Side: server | Area: services | Rust: {@code fn client_session(&self) -> &dyn ClientSession;} */
    Object client_session(Object... args);

    /** Side: server | Area: services | Rust: {@code fn render_assets(&self) -> &dyn RenderAssets;} */
    Object render_assets(Object... args);
}
