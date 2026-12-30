package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ModifyDefaultComponentsEvent {
    public static final String EVENT_ID = "ModifyDefaultComponentsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String item;
    /** Rust: {@code mut & 'a mut Map < String} */
    public Object components;

    public ModifyDefaultComponentsEvent() {}
}
