package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ProjectileImpactEvent {
    public static final String EVENT_ID = "ProjectileImpactEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code u32} */
    public int projectile;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code u32} */
    public int owner;
    /** Rust: {@code Option < u32 >} */
    public Object entity;
    /** Rust: {@code & 'a str} */
    public String entity_kind;
    /** Rust: {@code [i32 ; 3]} */
    public Object block;
    /** Rust: {@code [i32 ; 3]} */
    public Object face;
    /** Rust: {@code [f64 ; 3]} */
    public Object at;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ProjectileImpactEvent() {}
}
