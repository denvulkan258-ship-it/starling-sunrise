package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerSwapHandsEvent {
    public static final String EVENT_ID = "PlayerSwapHandsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code mut & 'a mut Option < ItemStack >} */
    public Object to_main_hand;
    /** Rust: {@code mut & 'a mut Option < ItemStack >} */
    public Object to_off_hand;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PlayerSwapHandsEvent() {}
}
