package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class TradeSelectEvent {
    public static final String EVENT_ID = "TradeSelectEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code Option < u32 >} */
    public Object villager;
    /** Rust: {@code usize} */
    public int index;

    public TradeSelectEvent() {}
}
