package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlacementContextEvent {
    public static final String EVENT_ID = "PlacementContextEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code & 'a PlacementContext} */
    public Object context;
    /** Rust: {@code Option < mod_api :: PlacementPlacer >} */
    public Object placer;

    public PlacementContextEvent() {}
}
