package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `GatherEffectScreenTooltipsEvent`: the tooltip of the effect panel the cursor is over beside the survival or creative inventory. `tooltip` starts empty when the panel's information is fully visible, or holds the full name then duration when compact or clipped. Each line has a colour as `rgba` packs it (`u32::MAX` keeps the text's own); add, change, reorder or remove lines, and an empty list draws nothing. `effect` is the effect the panel shows, `screen` the inventory. Asked each frame a rendered panel is hovered, only while a mod listens. Client-side.
 */
public final class GatherEffectScreenTooltips {
    public static final String ID = "gather_effect_screen_tooltips";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private GatherEffectScreenTooltips() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
