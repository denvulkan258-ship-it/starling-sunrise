package io.stainedust.api.host;

/**
 * Sunrise host area interface: ClientOptionsClientHost (16 methods).
 */
public interface ClientOptionsClientHost {
    /** Side: client | Area: client_options | Rust: {@code fn input_options(&self) -> ClientInputOptions;} */
    Object input_options(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn graphics_options(&self) -> ClientGraphicsOptions;} */
    Object graphics_options(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn set_session_vsync(&mut self, vsync: Option<bool>);} */
    Object set_session_vsync(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn set_session_clouds(&mut self, clouds: Option<CloudStatus>);} */
    Object set_session_clouds(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn set_session_view_bobbing(&mut self, view_bobbing: Option<bool>);} */
    Object set_session_view_bobbing(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn cloud_status(&self) -> CloudStatus;} */
    Object cloud_status(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn gui_options(&self) -> ClientGuiOptions;} */
    Object gui_options(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn gui_scale(&self) -> Option<u32>;} */
    Object gui_scale(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn window_size(&self) -> Option<[u32; 2]>; /// Side: client. /// A snapshot of the current chat preferences. fn chat_options(&self) -> ClientChatOptions;} */
    Object window_size(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn audio_options(&self) -> ClientAudioOptions;} */
    Object audio_options(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn shader_pack_active(&self) -> bool;} */
    Object shader_pack_active(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn shader_pack_state(&self) -> Option<ShaderPackState>;} */
    Object shader_pack_state(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn render_controls(&self) -> RenderControlsState;} */
    Object render_controls(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn render_control_capabilities(&self) -> RenderControlCapabilities;} */
    Object render_control_capabilities(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn apply_render_controls(&mut self, change: &RenderControlsChange);} */
    Object apply_render_controls(Object... args);

    /** Side: client | Area: client_options | Rust: {@code fn apply_vanilla_video_options(&mut self, change: &VanillaVideoOptionsChange);} */
    Object apply_vanilla_video_options(Object... args);
}
