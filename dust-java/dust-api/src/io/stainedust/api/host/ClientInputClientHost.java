package io.stainedust.api.host;

/**
 * Sunrise host area interface: ClientInputClientHost (20 methods).
 */
public interface ClientInputClientHost {
    /** Side: client | Area: client_input | Rust: {@code fn cursor(&self) -> [f32; 2]; /// Side: client. /// Resolve `owner`'s registered mapping `id` once after registration, usually in `client_setup`. /// Keep the handle for subsequent calls; save the owner and id, not the handle. Any mod can /// resolve, read, rebind or reset any registered mapping. /// Returns [`ModKeyRefusal::NotRegistered`] for an unknown owner or id and /// [`ModKeyRefusal::Unavailable`] when there is no client backend in this host. fn mod_key_mapping(&self, owner: &str, id: &str) -> Result<ModKeyMappingRef, ModKeyRefusal>;} */
    Object cursor(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn playing(&self) -> bool;} */
    Object playing(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn vanilla_key_mapping(&self, name: &str) -> Result<VanillaKeyMappingRef, MappingError>;} */
    Object vanilla_key_mapping(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn millis(&self) -> u64;} */
    Object millis(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn modifiers(&self) -> ClientModifiers;} */
    Object modifiers(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn clipboard_text(&self) -> Option<String>;} */
    Object clipboard_text(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn set_clipboard_text(&self, text: &str) -> bool;} */
    Object set_clipboard_text(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn confirm_link(&mut self, uri: &str, trusted: bool) -> Result<(), OpenLinkError>;} */
    Object confirm_link(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn open_path(&self, path: &std::path::Path) -> Result<(), OpenPathError>;} */
    Object open_path(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn is_mouse_grabbed(&self) -> bool;} */
    Object is_mouse_grabbed(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn set_mouse_grabbed(&mut self, grabbed: bool);} */
    Object set_mouse_grabbed(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn right_click_delay(&self) -> Option<u32>;} */
    Object right_click_delay(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn set_right_click_delay(&mut self, ticks: u32) -> bool;} */
    Object set_right_click_delay(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn inject_key(&mut self, key: &str, action: KeyAction, modifiers: ClientModifiers) -> bool;} */
    Object inject_key(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn inject_char(&mut self, ch: char) -> bool;} */
    Object inject_char(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn inject_pointer_move(&mut self, x: f32, y: f32) -> bool;} */
    Object inject_pointer_move(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn inject_pointer_button( &mut self, button: i32, pressed: bool, modifiers: ClientModifiers, ) -> bool;} */
    Object inject_pointer_button(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn inject_scroll(&mut self, x: f32, y: f32, dx: f32, dy: f32) -> bool;} */
    Object inject_scroll(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn set_os_cursor_hidden(&mut self, hidden: bool) -> bool;} */
    Object set_os_cursor_hidden(Object... args);

    /** Side: client | Area: client_input | Rust: {@code fn last_input_type(&self) -> InputType;} */
    Object last_input_type(Object... args);
}
