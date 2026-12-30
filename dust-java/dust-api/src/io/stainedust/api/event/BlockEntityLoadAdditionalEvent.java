package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockEntityLoadAdditionalEvent {
    public static final String EVENT_ID = "BlockEntityLoadAdditionalEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: BlockEntityTypeKey} */
    public Object id;
    /** Rust: {@code mod_api :: BlockEntityLevelReadScope < 'a >} */
    public Object subject;
    /** Rust: {@code & 'a Compound} */
    public Object tag;

    public BlockEntityLoadAdditionalEvent() {}
}
