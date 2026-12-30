package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RenderItemInFrameEvent {
    public static final String EVENT_ID = "RenderItemInFrameEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity_id;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public RenderItemInFrameEvent() {}
}
