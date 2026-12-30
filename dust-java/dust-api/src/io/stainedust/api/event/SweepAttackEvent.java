package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class SweepAttackEvent {
    public static final String EVENT_ID = "SweepAttackEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String target;
    /** Rust: {@code bool} */
    public boolean vanilla_sweep;
    /** Rust: {@code bool} */
    public boolean sweeping;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public SweepAttackEvent() {}
}
