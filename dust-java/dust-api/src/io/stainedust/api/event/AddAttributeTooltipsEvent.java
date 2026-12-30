package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class AddAttributeTooltipsEvent {
    public static final String EVENT_ID = "AddAttributeTooltipsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code Option < i32 >} */
    public Object player_entity_id;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code bool} */
    public boolean shown;
    /** Rust: {@code bool} */
    public boolean advanced;
    /** Rust: {@code bool} */
    public boolean creative;
    /** Rust: {@code mut & 'a mut Vec < (Text} */
    public Object lines;

    public AddAttributeTooltipsEvent() {}
}
