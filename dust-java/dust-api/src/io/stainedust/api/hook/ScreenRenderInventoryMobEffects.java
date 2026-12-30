package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Ahead of the effect panels beside the survival and creative inventories (`ScreenEvent.RenderInventoryMobEffects`, vanilla's `EffectsInInventory.extractRenderState`): `available_space` is the width in GUI pixels right of the container, at least 32 (with no effect to show, or less room, vanilla draws nothing and this does not fire). `compact` picks icons over full panels (vanilla's choice is compact under 120) and `horizontal_offset` shifts the stack right (negative left). Set `canceled` and the panels are not drawn: draw your own with `screen_render_post`. Once a frame while the screen draws them, on the window only; if the effects space changes within a frame (the recipe book opening between two layout builds), it is asked again for the new space. The exclusion areas follow this choice in the same frame.
 */
public final class ScreenRenderInventoryMobEffects {
    public static final String ID = "screen_render_inventory_mob_effects";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenRenderInventoryMobEffectsEvent";

    private ScreenRenderInventoryMobEffects() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
