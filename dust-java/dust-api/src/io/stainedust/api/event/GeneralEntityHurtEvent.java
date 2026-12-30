package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class GeneralEntityHurtEvent {
    public static final String EVENT_ID = "GeneralEntityHurtEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code mod_api :: EntityServerScope < 'a >} */
    public Object subject;
    /** Rust: {@code & 'a HurtSource < 'a >} */
    public Object source;
    /** Rust: {@code f32} */
    public float amount;
    /** Rust: {@code bool} */
    public boolean accepted;
    /** Rust: {@code bool} */
    public boolean mark_requested;
    /** Rust: {@code bool} */
    public boolean damage_event_requested;

    public GeneralEntityHurtEvent() {}
}
