package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `FluidTooltipEvent`: the tooltip of `stack`, a fluid the game draws a slot of (the recipe viewer's fluid wells), once its name, its amount in millibuckets and, with F3+H, its id are in `lines`, each with a colour as `rgba` packs it (`u32::MAX` keeps the text's own). Add, change, reorder or remove lines, and an empty list draws nothing. It fires before the tooltip is laid out or drawn, with no item and no `item_tooltip` involved: a tank's or a fluid slot's tooltip has neither. Asked each frame the tooltip shows, only while a mod listens. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface FluidTooltip {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void fluidTooltip(java.lang.Object stack, java.util.List<io.stainedust.api.tuple.Pair<java.lang.Object,java.lang.Integer>> lines, CallbackInfo ci);
}