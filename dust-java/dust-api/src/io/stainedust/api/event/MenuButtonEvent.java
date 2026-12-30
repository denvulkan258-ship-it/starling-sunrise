package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MenuButtonEvent {
    public static final String EVENT_ID = "MenuButtonEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String menu;
    /** Rust: {@code Option < & 'a str >} */
    public Object block;
    /** Rust: {@code & 'a mod_api :: item :: menu :: MenuButtonContext} */
    public Object context;
    /** Rust: {@code mod_api :: BlockEntityScope < 'a >} */
    public Object subject;
    /** Rust: {@code mut & 'a mut Option < mod_api :: ItemStack >} */
    public Object carried;

    public MenuButtonEvent() {}
}
