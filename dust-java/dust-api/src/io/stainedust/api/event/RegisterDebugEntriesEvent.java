package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterDebugEntriesEvent {
    public static final String EVENT_ID = "RegisterDebugEntriesEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Vec < DebugEntry >} */
    public Object entries;

    public RegisterDebugEntriesEvent() {}
}
