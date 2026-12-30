package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MobDespawnEvent {
    public static final String EVENT_ID = "MobDespawnEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code MobRef} */
    public Object mob;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code [f64 ; 3]} */
    public Object pos;
    /** Rust: {@code mut & 'a mut Despawn} */
    public Object result;

    public MobDespawnEvent() {}
}
