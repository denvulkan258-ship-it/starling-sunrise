package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterGameTestsEvent {
    public static final String EVENT_ID = "RegisterGameTestsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn GameTests} */
    public Object functions;

    public RegisterGameTestsEvent() {}
}
