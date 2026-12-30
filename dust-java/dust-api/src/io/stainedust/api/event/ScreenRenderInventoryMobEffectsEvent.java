package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenRenderInventoryMobEffectsEvent {
    public static final String EVENT_ID = "ScreenRenderInventoryMobEffectsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code i32} */
    public int available_space;
    /** Rust: {@code bool} */
    public boolean compact;
    /** Rust: {@code i32} */
    public int horizontal_offset;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ScreenRenderInventoryMobEffectsEvent() {}
}
