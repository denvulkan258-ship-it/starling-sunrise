package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Apply a registered pose (`HumanoidModel.ArmPose`'s transformer). Asked only for a selected registered pose, once per model and arm during humanoid extraction, in vanilla's physical-arm application order. Suppressed poses do not call the transformer. `humanoid` contains the selected poses after `get_arm_pose` answers. `right_arm` identifies the physical arm, not the hand. Write absolute pitch, yaw and roll in radians into `angles`; initially all components are non-finite, meaning preserve the base model angle. Each non-finite component is ignored. The ordinary swing and species animations still run afterward.
 */
public final class ArmPoseTransform {
    public static final String ID = "arm_pose_transform";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ArmPoseTransformEvent";

    private ArmPoseTransform() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
