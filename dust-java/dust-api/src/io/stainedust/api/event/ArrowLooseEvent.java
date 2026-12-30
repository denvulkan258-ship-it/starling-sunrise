package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ArrowLooseEvent {
    public static final String EVENT_ID = "ArrowLooseEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code bool} */
    public boolean has_ammo;
    /** Rust: {@code i32} */
    public int charge;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ArrowLooseEvent() {}
}
