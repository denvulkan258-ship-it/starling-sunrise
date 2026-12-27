package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Once per actual `HumanoidModel.setupAnim` invocation, after head/walk/riding setup and before arm priority/posing. `event.parts` lends the live [`crate::HumanoidPose`] for this callback, not a snapshot to replace or keep. `get` reads a present base part's local position and rotation; `set_position` and `set_rotation` write all three components immediately on any present base part, matching `HumanoidModel.setupAnim` with no finiteness gate. Later listeners see edits from earlier ones. Later vanilla ITEM, attack, crouch, bob and swim animation still apply. Armor stands then replace rotations with their saved pose, preserving position edits. `humanoid` contains this invocation's held stacks and use state. Time is captured for its view; `game_time` is absent outside a level, never wall time. The Host is read-only. No frame deduplication: layers that actually animate again get another invocation; copying parent poses does not dispatch.
 */
@SideAnnotation(Side.CLIENT)
public interface HumanoidSetupAnim {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void humanoidSetupAnim(java.lang.Integer entityid, java.lang.String entitytype, java.lang.Object humanoid, java.lang.Float partialtick, java.util.Optional<java.lang.Long> gametime, java.lang.Object parts, CallbackInfo ci);
}