package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class GetEquipmentDropChanceEvent {
    public static final String EVENT_ID = "GetEquipmentDropChanceEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code EquipmentSlot} */
    public Object slot;
    /** Rust: {@code & 'a HurtSource < 'a >} */
    public Object source;
    /** Rust: {@code bool} */
    public boolean recently_hit;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code f32} */
    public float original_chance;
    /** Rust: {@code bool} */
    public boolean preserved;
    /** Rust: {@code f32} */
    public float chance;

    public GetEquipmentDropChanceEvent() {}
}
