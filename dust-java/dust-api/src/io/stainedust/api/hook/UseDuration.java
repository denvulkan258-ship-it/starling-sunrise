package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `Item.getUseDuration` of `stack`, in ticks: `duration` arrives with vanilla's (a consumable's time, 72000 for a shield, a spear, a bow, 0 for an item with no use over time). A mod's own item with no `consumable`, `blocks_attacks` or kinetic weapon that answers above 0 is used over time on a right click, as an `Item.use` that calls `startUsingItem`, until it is let go or the time runs out (`living_entity_use_item_finish`). A consumable's time changes too, potions and the other vanilla items keep their own. Asked when a use starts, each tick a mod's item is in use, and each frame the hand draws one in use, on both sides. It has no user, as it is asked so often: answer from the stack alone.
 */
public final class UseDuration {
    public static final String ID = "use_duration";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:UseDurationEvent";

    private UseDuration() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
