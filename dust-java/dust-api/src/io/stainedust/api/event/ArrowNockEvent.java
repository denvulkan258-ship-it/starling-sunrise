package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ArrowNockEvent {
    public static final String EVENT_ID = "ArrowNockEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a ItemStack} */
    public Object bow;
    /** Rust: {@code Hand} */
    public Object hand;
    /** Rust: {@code bool} */
    public boolean has_ammo;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ArrowNockEvent() {}
}
