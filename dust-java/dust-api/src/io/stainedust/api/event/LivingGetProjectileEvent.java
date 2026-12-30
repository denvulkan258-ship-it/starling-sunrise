package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingGetProjectileEvent {
    public static final String EVENT_ID = "LivingGetProjectileEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code Option < u32 >} */
    public Object entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code & 'a ItemStack} */
    public Object weapon;
    /** Rust: {@code mut & 'a mut Option < ItemStack >} */
    public Object projectile;

    public LivingGetProjectileEvent() {}
}
