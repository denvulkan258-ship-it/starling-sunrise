package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ArmPoseTransformEvent {
    public static final String EVENT_ID = "ArmPoseTransformEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: CustomArmPose} */
    public Object pose;
    /** Rust: {@code & 'a mod_api :: HumanoidRenderState < 'a >} */
    public Object humanoid;
    /** Rust: {@code bool} */
    public boolean right_arm;
    /** Rust: {@code mut & 'a mut mod_api :: ArmAngles} */
    public Object angles;

    public ArmPoseTransformEvent() {}
}
