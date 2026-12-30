package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MenuSlotRulesEvent {
    public static final String EVENT_ID = "MenuSlotRulesEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String menu;
    /** Rust: {@code usize} */
    public int slot;
    /** Rust: {@code MenuContainer} */
    public Object container;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code & 'a MenuSlotContext < 'a >} */
    public Object context;
    /** Rust: {@code bool} */
    public boolean may_place;
    /** Rust: {@code bool} */
    public boolean may_pickup;
    /** Rust: {@code u32} */
    public int max_stack;

    public MenuSlotRulesEvent() {}
}
