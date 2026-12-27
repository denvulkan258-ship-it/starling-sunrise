package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `IClientItemExtensions.getArmPose`: the pose of the arm that holds `stack` in `hand`, as a humanoid model draws it (local and remote players and humanoid mobs). `humanoid` borrows both held stacks, the main arm, use state and selected poses before listeners answer; item declarations are included in those poses. Set `pose` to a vanilla or registered custom pose and it replaces what the item would give, whatever the use animation, a loaded crossbow or the item's own `arm_pose` declaration say; leave it unset to keep those. Asked once per draw per humanoid model and non-empty hand (vanilla's `AvatarRenderer.extractRenderState` → `getArmPose` runs at extraction, every frame), never for an empty hand, so the swing `humanoid.is_swinging` reports is the one `setupAnim` poses with on that draw. Abstain while it is set to keep a held pose from fighting the swing. A two-handed pose (`bow_and_arrow`, `crossbow_hold`, `crossbow_charge`) still poses the other hand as vanilla's does. Vanilla's `spear` pose poses an arm only for an item with a kinetic weapon. Register a custom pose with `ArmPosesRegistrar`, return `ArmPose::Custom` here, and write its angles in `arm_pose_transform`. Unknown registration slots are ignored. Mob-specific animations still run after the humanoid base pose, as in vanilla. Client-side, with a `ClientHost`.
 */
@SideAnnotation(Side.CLIENT)
public interface GetArmPose {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void getArmPose(java.lang.Integer entityid, java.lang.Object hand, java.lang.Object stack, java.lang.Object humanoid, java.util.Optional<java.lang.Object> pose, CallbackInfo ci);
}