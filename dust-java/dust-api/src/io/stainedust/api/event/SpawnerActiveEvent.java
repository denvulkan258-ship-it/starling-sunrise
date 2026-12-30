package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class SpawnerActiveEvent {
    public static final String EVENT_ID = "SpawnerActiveEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code Spawner} */
    public Object spawner;
    /** Rust: {@code bool} */
    public boolean active;

    public SpawnerActiveEvent() {}
}
