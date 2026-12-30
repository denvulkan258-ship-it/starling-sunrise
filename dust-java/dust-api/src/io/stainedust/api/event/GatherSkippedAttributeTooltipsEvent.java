package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class GatherSkippedAttributeTooltipsEvent {
    public static final String EVENT_ID = "GatherSkippedAttributeTooltipsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code Option < i32 >} */
    public Object player_entity_id;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code bool} */
    public boolean advanced;
    /** Rust: {@code bool} */
    public boolean creative;
    /** Rust: {@code bool} */
    public boolean skip_all;
    /** Rust: {@code mut & 'a mut Vec < String >} */
    public Object skipped_ids;
    /** Rust: {@code mut & 'a mut Vec < String >} */
    public Object skipped_groups;

    public GatherSkippedAttributeTooltipsEvent() {}
}
