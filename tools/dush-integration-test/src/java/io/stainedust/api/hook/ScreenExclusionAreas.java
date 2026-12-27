package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The hook `native_screen_exclusion` asks: a mod adds the rectangles it draws over `screen` (a side panel, a button column) to `areas`, in GUI pixels, `[x, y, width, height]`. NeoForge has no counterpart in the game; recipe viewers ask for it through their own API (`EmiExclusionArea`, JEI's `IGuiContainerHandler.getGuiExtraAreas`). Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface ScreenExclusionAreas {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void screenExclusionAreas(java.lang.Object screen, java.util.List<java.lang.Object> areas, CallbackInfo ci);
}