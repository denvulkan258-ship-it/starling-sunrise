package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class OnItemUseFirstEvent {
    public static final String EVENT_ID = "OnItemUseFirstEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a mod_api :: ItemStack} */
    public Object stack;
    /** Rust: {@code & 'a BlockClick < 'a >} */
    public Object click;

    public OnItemUseFirstEvent() {}
}
