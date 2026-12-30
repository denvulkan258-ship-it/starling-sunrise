package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerRecipeBookSettingsChangeEvent {
    public static final String EVENT_ID = "PlayerRecipeBookSettingsChangeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code mod_api :: RecipeBookIdentity} */
    public Object book;
    /** Rust: {@code bool} */
    public boolean open;
    /** Rust: {@code bool} */
    public boolean filtering;

    public PlayerRecipeBookSettingsChangeEvent() {}
}
