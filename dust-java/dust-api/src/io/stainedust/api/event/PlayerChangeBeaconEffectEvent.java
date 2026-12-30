package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerChangeBeaconEffectEvent {
    public static final String EVENT_ID = "PlayerChangeBeaconEffectEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code Option < EffectKey >} */
    public Object primary;
    /** Rust: {@code Option < EffectKey >} */
    public Object secondary;

    public PlayerChangeBeaconEffectEvent() {}
}
