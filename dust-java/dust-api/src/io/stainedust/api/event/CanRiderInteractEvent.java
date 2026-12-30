package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CanRiderInteractEvent {
    public static final String EVENT_ID = "CanRiderInteractEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: EntityClientScope < 'a >} */
    public Object subject;
    /** Rust: {@code bool} */
    public boolean allowed;

    public CanRiderInteractEvent() {}
}
