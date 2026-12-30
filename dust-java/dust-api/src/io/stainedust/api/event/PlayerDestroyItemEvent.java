package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerDestroyItemEvent {
    public static final String EVENT_ID = "PlayerDestroyItemEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;
    /** Rust: {@code & 'a ItemStack} */
    public Object original;
    /** Rust: {@code Option < Hand >} */
    public Object hand;

    public PlayerDestroyItemEvent() {}
}
