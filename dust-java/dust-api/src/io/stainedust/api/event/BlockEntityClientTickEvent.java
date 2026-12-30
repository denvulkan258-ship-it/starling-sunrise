package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockEntityClientTickEvent {
    public static final String EVENT_ID = "BlockEntityClientTickEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: BlockEntityClientScope < 'a >} */
    public Object subject;

    public BlockEntityClientTickEvent() {}
}
