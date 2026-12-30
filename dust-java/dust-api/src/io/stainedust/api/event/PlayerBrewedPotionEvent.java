package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerBrewedPotionEvent {
    public static final String EVENT_ID = "PlayerBrewedPotionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;

    public PlayerBrewedPotionEvent() {}
}
