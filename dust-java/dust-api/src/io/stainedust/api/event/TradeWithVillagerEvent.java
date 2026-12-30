package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class TradeWithVillagerEvent {
    public static final String EVENT_ID = "TradeWithVillagerEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int merchant;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code mut & 'a mut MerchantOffer} */
    public Object offer;

    public TradeWithVillagerEvent() {}
}
