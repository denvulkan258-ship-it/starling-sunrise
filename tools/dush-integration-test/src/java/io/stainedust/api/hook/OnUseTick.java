package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `Item.onUseTick` of `stack`, used by `entity` with `remaining` ticks left, always above 0: what a mod's own item does each tick it is used (cook, charge, drain). It comes where `ItemStack.onUseTick` calls the item, once `living_entity_use_item_tick` let the use go on: after a consumable's crumbs, for consumables, shields and mods' items (vanilla's other items do their own, and a kinetic weapon has none on the server). Both sides, as `living_entity_use_item_tick`: change the world only where this `Game` runs the world, not on a server's client. Runs every tick of every use: check the item first.
 */
@SideAnnotation(Side.BOTH)
public interface OnUseTick {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void onUseTick(java.lang.Object stack, java.util.Optional<java.lang.Integer> entity, java.lang.Integer remaining, CallbackInfo ci);
}