package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `Item.appendHoverText`: an item's own lines in its tooltip, after its name and before its components' (enchantments, lore, attributes). Add lines to `lines`, which arrives empty, each with a colour as `rgba` packs it (`u32::MAX` keeps the text's own); `Text::legacy` reads `§` codes. `context` is the same [`TooltipAppendContext`] passed to component appenders: player, advanced/creative/nested flags and vanilla `Item.TooltipContext.tickRate()` (the client level's rate, or 20 without a level). The stack has its components (`stack.data()`). Asked when lines are built for display or `ItemResource::tooltip`, except during reentrant line queries, when the stack hides its tooltip or for a crossbow's loaded projectile. NeoForge's `ItemTooltipEvent` is the corresponding line-building event; this scoped hook adds attached parts' lines before component lines are assembled. Afterwards [`Hooks::item_tooltip`] sees the finished list, including these parts' lines.
 */
public final class Tooltip {
    public static final String ID = "tooltip";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "";

    private Tooltip() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
