package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `GatherEffectScreenTooltipsEvent`: the tooltip of the effect panel the cursor is over beside the survival or creative inventory. `tooltip` starts empty when the panel's information is fully visible, or holds the full name then duration when compact or clipped. Each line has a colour as `rgba` packs it (`u32::MAX` keeps the text's own); add, change, reorder or remove lines, and an empty list draws nothing. `effect` is the effect the panel shows, `screen` the inventory. Asked each frame a rendered panel is hovered, only while a mod listens. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface GatherEffectScreenTooltips {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void gatherEffectScreenTooltips(java.lang.Object screen, java.lang.Object effect, java.util.List<io.stainedust.api.tuple.Pair<java.lang.Object,java.lang.Integer>> tooltip, CallbackInfo ci);
}