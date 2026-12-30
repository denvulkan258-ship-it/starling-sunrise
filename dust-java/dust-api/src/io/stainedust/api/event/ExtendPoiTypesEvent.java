package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ExtendPoiTypesEvent {
    public static final String EVENT_ID = "ExtendPoiTypesEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn PoiTypeExtensions} */
    public Object extensions;

    public ExtendPoiTypesEvent() {}
}
