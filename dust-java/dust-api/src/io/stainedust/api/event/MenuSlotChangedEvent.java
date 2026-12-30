package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MenuSlotChangedEvent {
    public static final String EVENT_ID = "MenuSlotChangedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String menu;
    /** Rust: {@code & 'a [MenuSlotChange]} */
    public Object changed;
    /** Rust: {@code & 'a MenuSlotContext < 'a >} */
    public Object context;
    /** Rust: {@code mut & 'a mut Vec < MenuSlotWrite >} */
    public Object outputs;

    public MenuSlotChangedEvent() {}
}
