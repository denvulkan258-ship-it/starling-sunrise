package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MakesPiglinsNeutralEvent {
    public static final String EVENT_ID = "MakesPiglinsNeutralEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code LivingRef} */
    public Object wearer;
    /** Rust: {@code bool} */
    public boolean neutral;

    public MakesPiglinsNeutralEvent() {}
}
