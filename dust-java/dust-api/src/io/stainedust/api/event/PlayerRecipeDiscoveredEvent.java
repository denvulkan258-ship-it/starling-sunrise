package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerRecipeDiscoveredEvent {
    public static final String EVENT_ID = "PlayerRecipeDiscoveredEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a str} */
    public String recipe;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PlayerRecipeDiscoveredEvent() {}
}
