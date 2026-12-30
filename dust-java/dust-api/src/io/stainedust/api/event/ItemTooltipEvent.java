package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ItemTooltipEvent {
    public static final String EVENT_ID = "ItemTooltipEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;
    /** Rust: {@code ItemStackView < 'a >} */
    public Object stack;
    /** Rust: {@code & 'a TooltipDisplay < 'a >} */
    public Object display;
    /** Rust: {@code bool} */
    public boolean advanced;
    /** Rust: {@code bool} */
    public boolean creative;
    /** Rust: {@code TooltipLines < 'a >} */
    public Object lines;

    public ItemTooltipEvent() {}
}
