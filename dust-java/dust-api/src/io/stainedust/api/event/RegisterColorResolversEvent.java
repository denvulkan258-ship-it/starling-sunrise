package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterColorResolversEvent {
    public static final String EVENT_ID = "RegisterColorResolversEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn ColorResolvers} */
    public Object resolvers;

    public RegisterColorResolversEvent() {}
}
