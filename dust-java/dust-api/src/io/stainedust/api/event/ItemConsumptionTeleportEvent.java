package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ItemConsumptionTeleportEvent {
    public static final String EVENT_ID = "ItemConsumptionTeleportEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: LivingRef} */
    public Object consumer;
    /** Rust: {@code & 'a mod_api :: ItemStack} */
    public Object consumed;
    /** Rust: {@code [f64 ; 3]} */
    public Object from;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object target;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ItemConsumptionTeleportEvent() {}
}
