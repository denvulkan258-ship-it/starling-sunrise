package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The hook `native_screen_exclusion` asks: a mod adds the rectangles it draws over `screen` (a side panel, a button column) to `areas`, in GUI pixels, `[x, y, width, height]`. NeoForge has no counterpart in the game; recipe viewers ask for it through their own API (`EmiExclusionArea`, JEI's `IGuiContainerHandler.getGuiExtraAreas`). Client-side.
 */
public final class ScreenExclusionAreas {
    public static final String ID = "screen_exclusion_areas";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ScreenExclusionAreasEvent";

    private ScreenExclusionAreas() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
