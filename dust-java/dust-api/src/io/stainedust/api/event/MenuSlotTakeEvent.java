package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MenuSlotTakeEvent {
    public static final String EVENT_ID = "MenuSlotTakeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String menu;
    /** Rust: {@code mod_api :: BlockEntityScope < 'a >} */
    public Object subject;
    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code usize} */
    public int slot;
    /** Rust: {@code & 'a mod_api :: ItemStack} */
    public Object taken;
    /** Rust: {@code Option < & 'a mod_api :: ItemStack >} */
    public Object left;

    public MenuSlotTakeEvent() {}
}
