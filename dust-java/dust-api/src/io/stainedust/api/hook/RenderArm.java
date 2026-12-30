package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before this window's player's first-person `left` or right arm is drawn (`RenderArmEvent`, in `renderPlayerArm` and `renderMapHand`): the empty main hand's arm, and the arms under a held map, never while the player is invisible. `player` and `player_entity_id` are the local player's UUID and entity id. `draw`'s pose stack starts at the arm model's origin, in blocks, posed as vanilla's arm is (with any `render_hand`), lit with the light at the eyes; add geometry with `draw.cube`, `draw.quad`, `draw.block` (taking a resolved `BlockState`) and `draw.item`. Set `canceled` to leave out vanilla's arm; what the mods drew stays. Client-side.
 */
public final class RenderArm {
    public static final String ID = "render_arm";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RenderArmEvent";

    private RenderArm() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
