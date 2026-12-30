package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `Item.onUseTick` of `stack`, used by `entity` with `remaining` ticks left, always above 0: what a mod's own item does each tick it is used (cook, charge, drain). It comes where `ItemStack.onUseTick` calls the item, once `living_entity_use_item_tick` let the use go on: after a consumable's crumbs, for consumables, shields and mods' items (vanilla's other items do their own, and a kinetic weapon has none on the server). Both sides, as `living_entity_use_item_tick`: change the world only where this `Game` runs the world, not on a server's client. Runs every tick of every use: check the item first.
 */
public final class OnUseTick {
    public static final String ID = "on_use_tick";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:OnUseTickEvent";

    private OnUseTick() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
