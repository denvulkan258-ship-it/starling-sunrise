package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class SettingChangedEvent {
    public static final String EVENT_ID = "SettingChangedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String mod_id;
    /** Rust: {@code & 'a str} */
    public String key;
    /** Rust: {@code SettingValue} */
    public Object value;

    public SettingChangedEvent() {}
}
