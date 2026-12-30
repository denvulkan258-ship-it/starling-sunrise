package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `FluidTooltipEvent`: the tooltip of `stack`, a fluid the game draws a slot of (the recipe viewer's fluid wells), once its name, its amount in millibuckets and, with F3+H, its id are in `lines`, each with a colour as `rgba` packs it (`u32::MAX` keeps the text's own). Add, change, reorder or remove lines, and an empty list draws nothing. It fires before the tooltip is laid out or drawn, with no item and no `item_tooltip` involved: a tank's or a fluid slot's tooltip has neither. Asked each frame the tooltip shows, only while a mod listens. Client-side.
 */
public final class FluidTooltip {
    public static final String ID = "fluid_tooltip";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:FluidTooltipEvent";

    private FluidTooltip() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
