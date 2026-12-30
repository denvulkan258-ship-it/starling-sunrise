package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ClientAttackTargetEvent {
    public static final String EVENT_ID = "ClientAttackTargetEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Vec < EntityRef >} */
    public Object targets;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ClientAttackTargetEvent() {}
}
