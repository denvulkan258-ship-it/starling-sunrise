package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingEquipmentChangeEvent {
    public static final String EVENT_ID = "LivingEquipmentChangeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LivingRef} */
    public Object entity;
    /** Rust: {@code EquipmentSlot} */
    public Object slot;
    /** Rust: {@code Option < ItemStackView < 'a > >} */
    public Object from;
    /** Rust: {@code Option < ItemStackView < 'a > >} */
    public Object to;

    public LivingEquipmentChangeEvent() {}
}
