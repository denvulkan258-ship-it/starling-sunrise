package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ModifyCustomSpawnersEvent {
    public static final String EVENT_ID = "ModifyCustomSpawnersEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: LevelRef} */
    public Object level;
    /** Rust: {@code mut & 'a mut mod_api :: CustomSpawnersEditor} */
    public Object spawners;

    public ModifyCustomSpawnersEvent() {}
}
