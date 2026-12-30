package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterBlockTintSourcesEvent {
    public static final String EVENT_ID = "RegisterBlockTintSourcesEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn BlockTintSources} */
    public Object sources;

    public RegisterBlockTintSourcesEvent() {}
}
