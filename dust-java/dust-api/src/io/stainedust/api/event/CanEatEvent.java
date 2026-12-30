package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CanEatEvent {
    public static final String EVENT_ID = "CanEatEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code PlayerRef} */
    public Object player;
    /** Rust: {@code Option < & 'a ItemStack >} */
    public Object stack;
    /** Rust: {@code bool} */
    public boolean vanilla_can_eat;

    public CanEatEvent() {}
}
