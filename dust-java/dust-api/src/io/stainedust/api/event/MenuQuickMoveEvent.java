package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MenuQuickMoveEvent {
    public static final String EVENT_ID = "MenuQuickMoveEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: BlockEntityTypeKey} */
    public Object kind;
    /** Rust: {@code mod_api :: BlockEntityScope < 'a >} */
    public Object subject;
    /** Rust: {@code usize} */
    public int container_slots;
    /** Rust: {@code usize} */
    public int slot;
    /** Rust: {@code mut & 'a mut Option < mod_api :: ItemStack >} */
    public Object stack;

    public MenuQuickMoveEvent() {}
}
