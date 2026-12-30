package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterClientCommandsEvent {
    public static final String EVENT_ID = "RegisterClientCommandsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Vec < mod_api :: ClientCommandRegistration >} */
    public Object commands;

    public RegisterClientCommandsEvent() {}
}
