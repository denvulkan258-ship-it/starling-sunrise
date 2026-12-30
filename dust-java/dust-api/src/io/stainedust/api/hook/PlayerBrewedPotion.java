package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player took `stack` from a brewing stand bottle slot (`BrewingStandMenu.PotionSlot.onTake`): `player` is their UUID and `player_entity_id` their network id.
 */
public final class PlayerBrewedPotion {
    public static final String ID = "player_brewed_potion";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerBrewedPotionEvent";

    private PlayerBrewedPotion() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
