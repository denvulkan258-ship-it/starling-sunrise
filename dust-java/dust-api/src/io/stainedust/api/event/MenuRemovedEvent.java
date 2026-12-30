package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MenuRemovedEvent {
    public static final String EVENT_ID = "MenuRemovedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String menu;
    /** Rust: {@code Option < & 'a str >} */
    public Object block;
    /** Rust: {@code Option < PlayerRef >} */
    public Object player;
    /** Rust: {@code u128} */
    public Object uuid;
    /** Rust: {@code i32} */
    public int window;
    /** Rust: {@code Option < Hand >} */
    public Object opening_hand;
    /** Rust: {@code & 'a [Option < ItemStack >]} */
    public Object owned_slots;

    public MenuRemovedEvent() {}
}
