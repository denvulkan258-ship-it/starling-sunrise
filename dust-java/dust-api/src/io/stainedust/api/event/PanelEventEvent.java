package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PanelEventEvent {
    public static final String EVENT_ID = "PanelEventEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String mod_id;
    /** Rust: {@code & 'a PanelEvent} */
    public Object event;

    public PanelEventEvent() {}
}
