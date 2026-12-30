package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before one first-person hand of this window's player is drawn (`RenderHandEvent`, client): a hand that holds an item or a map, the empty main hand's arm, and the empty off hand, where vanilla draws nothing. Adjust `render`'s pose, draw in the hand with `draw`, or cancel the default geometry; what the mods drew stays. Equip progress includes the item's swap scale. `draw`'s pose stack starts in the hands' view space, in blocks, +x right, +y up, -z into the screen, under the hand sway and before vanilla's per-item transforms; both hands share it, and `render.hand` says which one is asked. It is lit with the light at the eyes. Add geometry with `draw.cube`, `draw.quad`, `draw.block` (taking a resolved `BlockState`) and `draw.item`. [`HandDrawContext::render_arm`](crate::HandDrawContext::render_arm) submits either physical arm with the local avatar's skin, sleeve and model width, at the current draw pose and light. The submitted geometry joins the hand's own vertices, ahead of vanilla's: the hand's field of view, the view bob, a shader pack's hand pass and `hand_drawn` see it as they see vanilla's hand. Unlike NeoForge, the pose stack is `draw`'s own: turning it moves what you draw, `render`'s pose moves the default geometry, and player render state is not exposed.
 */
public final class RenderHand {
    public static final String ID = "render_hand";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private RenderHand() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
