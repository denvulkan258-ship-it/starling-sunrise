package io.stainedust.api.host;

/**
 * Sunrise host area interface: MenusClientBackendMut (5 methods).
 */
public interface MenusClientBackendMut {
    /** Side: client | Area: menus | Rust: {@code fn menu_click(&mut self, menu: MenuRef, clicks: &[MenuClick]) -> bool;} */
    Object menu_click(Object... args);

    /** Side: client | Area: menus | Rust: {@code fn menu_destroy_carried(&mut self, menu: MenuRef) -> Result<bool, CarriedDestroyError>;} */
    Object menu_destroy_carried(Object... args);

    /** Side: client | Area: menus | Rust: {@code fn menu_close(&mut self, menu: MenuRef) -> bool;} */
    Object menu_close(Object... args);

    /** Side: client | Area: menus | Rust: {@code fn menu_click_button(&mut self, menu: MenuRef, button: i32) -> bool;} */
    Object menu_click_button(Object... args);

    /** Side: client | Area: menus | Rust: {@code fn menu_cancel_quick_craft(&mut self, menu: MenuRef) -> bool;} */
    Object menu_cancel_quick_craft(Object... args);
}
