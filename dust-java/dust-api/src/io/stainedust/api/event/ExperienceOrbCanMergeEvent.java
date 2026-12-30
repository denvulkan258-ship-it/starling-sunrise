package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ExperienceOrbCanMergeEvent {
    public static final String EVENT_ID = "ExperienceOrbCanMergeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code u32} */
    public int into;
    /** Rust: {@code u32} */
    public int from;
    /** Rust: {@code i32} */
    public int into_value;
    /** Rust: {@code i32} */
    public int from_value;
    /** Rust: {@code bool} */
    public boolean can_merge;

    public ExperienceOrbCanMergeEvent() {}
}
