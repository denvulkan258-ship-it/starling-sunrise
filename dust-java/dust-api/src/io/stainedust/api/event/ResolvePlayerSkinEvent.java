package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ResolvePlayerSkinEvent {
    public static final String EVENT_ID = "ResolvePlayerSkinEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Option < mod_api :: PlayerSkinOverride >} */
    public Object selection;

    public ResolvePlayerSkinEvent() {}
}
