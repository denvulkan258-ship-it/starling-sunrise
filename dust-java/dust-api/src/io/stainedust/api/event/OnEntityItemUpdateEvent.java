package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class OnEntityItemUpdateEvent {
    public static final String EVENT_ID = "OnEntityItemUpdateEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: ItemEntityServerScope < 'a >} */
    public Object subject;

    public OnEntityItemUpdateEvent() {}
}
