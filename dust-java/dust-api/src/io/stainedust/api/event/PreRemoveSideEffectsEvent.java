package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PreRemoveSideEffectsEvent {
    public static final String EVENT_ID = "PreRemoveSideEffectsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code BlockEntityDataView < 'a >} */
    public Object entity;
    /** Rust: {@code mut & 'a mut dyn BlockRemovalEffects} */
    public Object effects;

    public PreRemoveSideEffectsEvent() {}
}
