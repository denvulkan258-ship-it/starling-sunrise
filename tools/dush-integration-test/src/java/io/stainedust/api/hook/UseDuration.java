package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `Item.getUseDuration` of `stack`, in ticks: `duration` arrives with vanilla's (a consumable's time, 72000 for a shield, a spear, a bow, 0 for an item with no use over time). A mod's own item with no `consumable`, `blocks_attacks` or kinetic weapon that answers above 0 is used over time on a right click, as an `Item.use` that calls `startUsingItem`, until it is let go or the time runs out (`living_entity_use_item_finish`). A consumable's time changes too, potions and the other vanilla items keep their own. Asked when a use starts, each tick a mod's item is in use, and each frame the hand draws one in use, on both sides. It has no user, as it is asked so often: answer from the stack alone.
 */
@SideAnnotation(Side.BOTH)
public interface UseDuration {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void useDuration(java.lang.Object stack, java.lang.Integer duration, CallbackInfo ci);
}