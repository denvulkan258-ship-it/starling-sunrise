package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class AffectNeighborsAfterRemovalEvent {
    public static final String EVENT_ID = "AffectNeighborsAfterRemovalEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code bool} */
    public boolean moved;
    /** Rust: {@code mut & 'a mut Vec < NeighbourUpdate >} */
    public Object updates;

    public AffectNeighborsAfterRemovalEvent() {}
}
