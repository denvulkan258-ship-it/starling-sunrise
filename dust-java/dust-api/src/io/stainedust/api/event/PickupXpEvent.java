package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PickupXpEvent {
    public static final String EVENT_ID = "PickupXpEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code ExperienceOrbRef} */
    public Object orb;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PickupXpEvent() {}
}
