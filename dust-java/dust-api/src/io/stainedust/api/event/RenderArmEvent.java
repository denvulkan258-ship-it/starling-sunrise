package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RenderArmEvent {
    public static final String EVENT_ID = "RenderArmEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;
    /** Rust: {@code bool} */
    public boolean left;
    /** Rust: {@code mut & 'a mut dyn BlockEntityDrawContext} */
    public Object draw;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public RenderArmEvent() {}
}
