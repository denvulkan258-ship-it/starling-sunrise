package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CreatorModIdEvent {
    public static final String EVENT_ID = "CreatorModIdEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code mut & 'a mut Option < String >} */
    public Object mod_id;

    public CreatorModIdEvent() {}
}
