package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingChangeTargetEvent {
    public static final String EVENT_ID = "LivingChangeTargetEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code MobRef} */
    public Object mob;
    /** Rust: {@code Option < LivingRef >} */
    public Object original_target;
    /** Rust: {@code mut & 'a mut Option < LivingRef >} */
    public Object new_target;
    /** Rust: {@code bool} */
    public boolean is_brain;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public LivingChangeTargetEvent() {}
}
