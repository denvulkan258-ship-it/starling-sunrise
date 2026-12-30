package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerHeartTypeEvent {
    public static final String EVENT_ID = "PlayerHeartTypeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut mod_api :: client :: hud_layout :: HeartKind} */
    public Object kind;

    public PlayerHeartTypeEvent() {}
}
