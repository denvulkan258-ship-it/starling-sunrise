package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ConsumeEffectEvent {
    public static final String EVENT_ID = "ConsumeEffectEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code & 'a sunrise_core :: nbt :: Tag} */
    public Object data;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code mod_api :: EntityRef} */
    public Object user;

    public ConsumeEffectEvent() {}
}
