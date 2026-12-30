package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RenderNameTagCanRenderEvent {
    public static final String EVENT_ID = "RenderNameTagCanRenderEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity_id;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code bool} */
    public boolean vanilla_visible;
    /** Rust: {@code bool} */
    public boolean visible;
    /** Rust: {@code mut & 'a mut Option < String >} */
    public Object text;

    public RenderNameTagCanRenderEvent() {}
}
