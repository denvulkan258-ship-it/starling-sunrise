package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EnderPearlTeleportEvent {
    public static final String EVENT_ID = "EnderPearlTeleportEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code EntityRef} */
    public Object owner;
    /** Rust: {@code u32} */
    public int pearl;
    /** Rust: {@code [f64 ; 3]} */
    public Object from;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object target;
    /** Rust: {@code f32} */
    public float damage;
    /** Rust: {@code Option < u32 >} */
    public Object hit_entity;
    /** Rust: {@code [i32 ; 3]} */
    public Object hit_block;
    /** Rust: {@code [i32 ; 3]} */
    public Object hit_face;
    /** Rust: {@code [f64 ; 3]} */
    public Object hit_at;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public EnderPearlTeleportEvent() {}
}
