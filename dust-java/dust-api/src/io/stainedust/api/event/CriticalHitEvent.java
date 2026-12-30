package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CriticalHitEvent {
    public static final String EVENT_ID = "CriticalHitEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String target_kind;
    /** Rust: {@code bool} */
    public boolean vanilla_critical;
    /** Rust: {@code bool} */
    public boolean critical;
    /** Rust: {@code f32} */
    public float damage_multiplier;

    public CriticalHitEvent() {}
}
