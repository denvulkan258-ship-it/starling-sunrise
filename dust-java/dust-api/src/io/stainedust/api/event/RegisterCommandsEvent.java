package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterCommandsEvent {
    public static final String EVENT_ID = "RegisterCommandsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Vec < mod_api :: CommandRegistration >} */
    public Object commands;

    public RegisterCommandsEvent() {}
}
