package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before this window's player's first-person `left` or right arm is drawn (`RenderArmEvent`, in `renderPlayerArm` and `renderMapHand`): the empty main hand's arm, and the arms under a held map, never while the player is invisible. `player` and `player_entity_id` are the local player's UUID and entity id. `draw`'s pose stack starts at the arm model's origin, in blocks, posed as vanilla's arm is (with any `render_hand`), lit with the light at the eyes; add geometry with `draw.cube`, `draw.quad`, `draw.block` (taking a resolved `BlockState`) and `draw.item`. Set `canceled` to leave out vanilla's arm; what the mods drew stays. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface RenderArm {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void renderArm(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.Boolean left, java.lang.Object draw, java.lang.Boolean canceled, CallbackInfo ci);
}