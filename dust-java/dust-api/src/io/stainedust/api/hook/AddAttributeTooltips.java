package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `AddAttributeTooltipsEvent`: the lines that follow a stack's attribute lines (`ItemStack.addAttributeTooltips`), after the modifiers the stack shows and `gather_skipped_attribute_tooltips` left in. Push lines to `lines`, each with a colour as `rgba` packs it (`u32::MAX` keeps the text's own); they land beside the attribute lines without finding where those end. `shown` is whether the stack's `minecraft:tooltip_display` shows the attribute modifiers (`shouldShow`); the hook is asked either way. `player` and `player_entity_id` are the local player's, `None` for the recipe book's search text, which has none and drops the colours, and for a stack nested in another's tooltip (a crossbow's loaded projectile); `advanced` (F3+H) and `creative` (a creative tab's own slot) are the tooltip's `TooltipFlag`. Asked when lines are built for display, recipe book search or `ItemResource::tooltip`. Display and resource-query builds skip it when the stack hides its entire tooltip. Reentrant line queries do not dispatch it. Client-side, only while a mod listens. A component deeper than 512 nodes refuses capture or the whole writeback; no event field is applied if any Text field fails conversion.
 */
public final class AddAttributeTooltips {
    public static final String ID = "add_attribute_tooltips";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:AddAttributeTooltipsEvent";

    private AddAttributeTooltips() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
