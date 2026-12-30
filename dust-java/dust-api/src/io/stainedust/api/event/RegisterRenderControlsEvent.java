package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterRenderControlsEvent {
    public static final String EVENT_ID = "RegisterRenderControlsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Vec < () >} */
    public Object providers;

    public RegisterRenderControlsEvent() {}
}
