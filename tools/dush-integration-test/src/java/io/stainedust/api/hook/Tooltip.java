package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `Item.appendHoverText`: an item's own lines in its tooltip, after its name and before its components' (enchantments, lore, attributes). Add lines to `lines`, which arrives empty, each with a colour as `rgba` packs it (`u32::MAX` keeps the text's own); `Text::legacy` reads `§` codes. `context` is the same [`TooltipAppendContext`] passed to component appenders: player, advanced/creative/nested flags and vanilla `Item.TooltipContext.tickRate()` (the client level's rate, or 20 without a level). The stack has its components (`stack.data()`). Asked when lines are built for display or `ItemResource::tooltip`, except during reentrant line queries, when the stack hides its tooltip or for a crossbow's loaded projectile. NeoForge's `ItemTooltipEvent` is the corresponding line-building event; this scoped hook adds attached parts' lines before component lines are assembled. Afterwards [`Hooks::item_tooltip`] sees the finished list, including these parts' lines.
 */
@SideAnnotation(Side.CLIENT)
public interface Tooltip {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void tooltip(java.lang.Object stack, java.lang.Object context, java.util.List<io.stainedust.api.tuple.Pair<java.lang.Object,java.lang.Integer>> lines, CallbackInfo ci);
}