package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ItemModelPropertyEvent {
    public static final String EVENT_ID = "ItemModelPropertyEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String property;
    /** Rust: {@code & 'a mod_api :: ItemStack} */
    public Object stack;
    /** Rust: {@code i32} */
    public int bundle_selected;
    /** Rust: {@code bool} */
    public boolean value;

    public ItemModelPropertyEvent() {}
}
