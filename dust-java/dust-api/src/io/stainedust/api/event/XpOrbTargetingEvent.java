package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class XpOrbTargetingEvent {
    public static final String EVENT_ID = "XpOrbTargetingEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code EntityRef} */
    public Object orb;
    /** Rust: {@code f64} */
    public double scan_distance;
    /** Rust: {@code mut & 'a mut Option < PlayerRef >} */
    public Object following;

    public XpOrbTargetingEvent() {}
}
