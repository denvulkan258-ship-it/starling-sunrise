package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockEntitySaveAdditionalEvent {
    public static final String EVENT_ID = "BlockEntitySaveAdditionalEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: BlockEntityTypeKey} */
    public Object id;
    /** Rust: {@code BlockEntityRef} */
    public Object entity;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code LevelRef} */
    public Object level;
    /** Rust: {@code mut & 'a mut Compound} */
    public Object tag;

    public BlockEntitySaveAdditionalEvent() {}
}
