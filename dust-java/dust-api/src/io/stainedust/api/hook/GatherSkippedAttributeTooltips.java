package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `GatherSkippedAttributeTooltipsEvent`: the attribute modifiers a stack's tooltip leaves out (`ItemStack.addAttributeTooltips`), asked once before its attribute lines are built. Set `skip_all` to hide every one, push modifier ids (`minecraft:base_attack_damage`, a bare name is `minecraft:`'s) to `skipped_ids`, or `EquipmentSlotGroup` names (`mainhand`, `armor`, `any`) to `skipped_groups`; a slot group with nothing left shows no heading. Display and resource-query builds skip it when `minecraft:tooltip_display` hides the attribute modifiers or the entire tooltip. `player` and `player_entity_id` are the local player's, or `None` for recipe book search and a stack nested in another's tooltip (a crossbow's loaded projectile). `advanced` (F3+H) and `creative` are the tooltip's `TooltipFlag`. Asked when lines are built for display, recipe book search or `ItemResource::tooltip`, except during reentrant line queries. Client-side, only while a mod listens.
 */
public final class GatherSkippedAttributeTooltips {
    public static final String ID = "gather_skipped_attribute_tooltips";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:GatherSkippedAttributeTooltipsEvent";

    private GatherSkippedAttributeTooltips() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
