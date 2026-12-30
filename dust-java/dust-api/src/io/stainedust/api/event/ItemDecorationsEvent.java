package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ItemDecorationsEvent {
    public static final String EVENT_ID = "ItemDecorationsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code f32} */
    public float x;
    /** Rust: {@code f32} */
    public float y;
    /** Rust: {@code mut & 'a mut dyn GuiCanvas} */
    public Object draw;

    public ItemDecorationsEvent() {}
}
