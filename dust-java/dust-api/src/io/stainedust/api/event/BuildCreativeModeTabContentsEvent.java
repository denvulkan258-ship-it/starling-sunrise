package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BuildCreativeModeTabContentsEvent {
    public static final String EVENT_ID = "BuildCreativeModeTabContentsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String tab;
    /** Rust: {@code & 'a [String]} */
    public Object features;
    /** Rust: {@code mod_api :: CreativeTabPermissions} */
    public Object permissions;
    /** Rust: {@code mut & 'a mut dyn mod_api :: CreativeTabOutput} */
    public Object output;

    public BuildCreativeModeTabContentsEvent() {}
}
