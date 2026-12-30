package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RenderNameTagDoRenderEvent {
    public static final String EVENT_ID = "RenderNameTagDoRenderEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity_id;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code NameTagLine} */
    public Object line;
    /** Rust: {@code & 'a str} */
    public String content;
    /** Rust: {@code [f64 ; 3]} */
    public Object attachment;
    /** Rust: {@code f32} */
    public float partial_tick;
    /** Rust: {@code mut & 'a mut dyn BlockEntityDrawContext} */
    public Object draw;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public RenderNameTagDoRenderEvent() {}
}
