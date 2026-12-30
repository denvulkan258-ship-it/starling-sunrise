package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockEntityTickEvent {
    public static final String EVENT_ID = "BlockEntityTickEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: BlockEntityTypeKey} */
    public Object kind;
    /** Rust: {@code mod_api :: BlockEntityScope < 'a >} */
    public Object subject;

    public BlockEntityTickEvent() {}
}
