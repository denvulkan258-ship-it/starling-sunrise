package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Apply a registered pose (`HumanoidModel.ArmPose`'s transformer). Asked only for a selected registered pose, once per model and arm during humanoid extraction, in vanilla's physical-arm application order. Suppressed poses do not call the transformer. `humanoid` contains the selected poses after `get_arm_pose` answers. `right_arm` identifies the physical arm, not the hand. Write absolute pitch, yaw and roll in radians into `angles`; initially all components are non-finite, meaning preserve the base model angle. Each non-finite component is ignored. The ordinary swing and species animations still run afterward.
 */
@SideAnnotation(Side.CLIENT)
public interface ArmPoseTransform {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void armPoseTransform(java.lang.Object pose, java.lang.Object humanoid, java.lang.Boolean rightarm, java.lang.Object angles, CallbackInfo ci);
}