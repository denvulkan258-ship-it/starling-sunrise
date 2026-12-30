package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class GetArmPoseEvent {
    public static final String EVENT_ID = "GetArmPoseEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity_id;
    /** Rust: {@code Hand} */
    public Object hand;
    /** Rust: {@code & 'a mod_api :: ItemStack} */
    public Object stack;
    /** Rust: {@code & 'a mod_api :: HumanoidRenderState < 'a >} */
    public Object humanoid;

    public GetArmPoseEvent() {}
}
