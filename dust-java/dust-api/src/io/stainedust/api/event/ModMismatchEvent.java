package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ModMismatchEvent {
    public static final String EVENT_ID = "ModMismatchEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a [mod_api :: ModMismatch]} */
    public Object mismatches;

    public ModMismatchEvent() {}
}
