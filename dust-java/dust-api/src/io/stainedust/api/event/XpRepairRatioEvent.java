package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class XpRepairRatioEvent {
    public static final String EVENT_ID = "XpRepairRatioEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code u32} */
    public int experience;
    /** Rust: {@code f32} */
    public float ratio;

    public XpRepairRatioEvent() {}
}
