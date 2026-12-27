package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `AddAttributeTooltipsEvent`: the lines that follow a stack's attribute lines (`ItemStack.addAttributeTooltips`), after the modifiers the stack shows and `gather_skipped_attribute_tooltips` left in. Push lines to `lines`, each with a colour as `rgba` packs it (`u32::MAX` keeps the text's own); they land beside the attribute lines without finding where those end. `shown` is whether the stack's `minecraft:tooltip_display` shows the attribute modifiers (`shouldShow`); the hook is asked either way. `player` and `player_entity_id` are the local player's, `None` for the recipe book's search text, which has none and drops the colours, and for a stack nested in another's tooltip (a crossbow's loaded projectile); `advanced` (F3+H) and `creative` (a creative tab's own slot) are the tooltip's `TooltipFlag`. Asked when lines are built for display, recipe book search or `ItemResource::tooltip`. Display and resource-query builds skip it when the stack hides its entire tooltip. Reentrant line queries do not dispatch it. Client-side, only while a mod listens. A component deeper than 512 nodes refuses capture or the whole writeback; no event field is applied if any Text field fails conversion.
 */
@SideAnnotation(Side.CLIENT)
public interface AddAttributeTooltips {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void addAttributeTooltips(java.util.Optional<java.math.BigInteger> player, java.util.Optional<java.lang.Integer> playerentityid, java.lang.Object stack, java.lang.Boolean shown, java.lang.Boolean advanced, java.lang.Boolean creative, java.util.List<io.stainedust.api.tuple.Pair<java.lang.Object,java.lang.Integer>> lines, CallbackInfo ci);
}