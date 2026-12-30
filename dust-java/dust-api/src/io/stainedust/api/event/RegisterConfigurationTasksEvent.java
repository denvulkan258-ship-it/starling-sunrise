package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterConfigurationTasksEvent {
    public static final String EVENT_ID = "RegisterConfigurationTasksEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: ConfigurationConnection} */
    public Object connection;
    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;

    public RegisterConfigurationTasksEvent() {}
}
