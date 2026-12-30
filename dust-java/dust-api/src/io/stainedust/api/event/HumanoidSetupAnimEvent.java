package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class HumanoidSetupAnimEvent {
    public static final String EVENT_ID = "HumanoidSetupAnimEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity_id;
    /** Rust: {@code & 'a str} */
    public String entity_type;
    /** Rust: {@code & 'a HumanoidRenderState < 'a >} */
    public Object humanoid;
    /** Rust: {@code f32} */
    public float partial_tick;
    /** Rust: {@code Option < i64 >} */
    public Object game_time;
    /** Rust: {@code mut & 'a mut dyn HumanoidPose} */
    public Object parts;

    public HumanoidSetupAnimEvent() {}
}
