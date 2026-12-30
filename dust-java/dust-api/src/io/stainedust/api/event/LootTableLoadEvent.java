package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LootTableLoadEvent {
    public static final String EVENT_ID = "LootTableLoadEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String id;
    /** Rust: {@code mut & 'a mut Value} */
    public Object table;

    public LootTableLoadEvent() {}
}
