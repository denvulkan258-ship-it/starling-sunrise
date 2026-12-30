package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockEntityOnLoadEvent {
    public static final String EVENT_ID = "BlockEntityOnLoadEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockEntityTypeKey} */
    public Object id;
    /** Rust: {@code mod_api :: BlockEntitySideScope < 'a >} */
    public Object subject;

    public BlockEntityOnLoadEvent() {}
}
