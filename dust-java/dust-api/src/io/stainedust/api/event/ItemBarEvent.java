package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ItemBarEvent {
    public static final String EVENT_ID = "ItemBarEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code mut & 'a mut Option < (i32} */
    public Object bar;

    public ItemBarEvent() {}
}
