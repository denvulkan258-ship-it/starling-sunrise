package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `ItemTooltipEvent`: the whole tooltip of `stack` (`ItemStack.getTooltipLines`), once its name, the item's own lines, the components' lines, the advanced lines and the operator warning are in `lines`, each with a colour as `rgba` packs it (`u32::MAX` keeps the text's own). Add, change, reorder or remove lines. `player` and `player_entity_id` are the local player's, `stack` borrows the stack lazily (`ItemStackView::project` copies components on demand), `display` borrows the stack's `minecraft:tooltip_display`, `advanced` (F3+H) and `creative` (a creative tab's own slot) are its `TooltipFlag`, and `lines` mutates the live tooltip directly with per-edit `TextFormError` validation so one invalid edit leaves all other lines intact. Asked when item tooltip lines are built, for the game's display or `ItemResource::tooltip`. Never asked for a hidden tooltip, a crossbow's loaded projectile or a query made during item tooltip line construction. Queries outside line construction can dispatch this event, but never gather images or draw. Client-side. This global event is distinct from [`ItemPart::tooltip`], which runs at the earlier `Item.appendHoverText` position, before component lines. Parts' lines therefore come first; this event sees the finished list including them, for any item, even one with no attached parts. Replacements are used in memory; they are not subject to serialized component limits.
 */
public final class ItemTooltip {
    public static final String ID = "item_tooltip";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ItemTooltipEvent";

    private ItemTooltip() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
