package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class AddSectionGeometryEvent {
    public static final String EVENT_ID = "AddSectionGeometryEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn mod_api :: SectionGeometryRenderers} */
    public Object renderers;

    public AddSectionGeometryEvent() {}
}
