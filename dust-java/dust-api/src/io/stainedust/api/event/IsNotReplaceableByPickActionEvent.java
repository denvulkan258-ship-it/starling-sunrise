package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class IsNotReplaceableByPickActionEvent {
    public static final String EVENT_ID = "IsNotReplaceableByPickActionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code u32} */
    public int slot;
    /** Rust: {@code bool} */
    public boolean not_replaceable;

    public IsNotReplaceableByPickActionEvent() {}
}
