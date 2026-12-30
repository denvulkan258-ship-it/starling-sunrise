package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockEntityDataReceivedEvent {
    public static final String EVENT_ID = "BlockEntityDataReceivedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: BlockEntityClientReadScope < 'a >} */
    public Object subject;
    /** Rust: {@code BlockEntityDataSource} */
    public Object source;
    /** Rust: {@code & 'a sunrise_core :: nbt :: Compound} */
    public Object tag;

    public BlockEntityDataReceivedEvent() {}
}
