package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `PlayerSwitchHotbarSlotEvent.Post`: a server player switched from hotbar slot `old_slot` to `new_slot` (0 to 8), after the selected slot changed and a main-hand item use stopped. Fired only when the slot differs and `player_switch_hotbar_slot_pre` didn't cancel it. The player's state is not swapped in.
 */
public final class PlayerSwitchHotbarSlotPost {
    public static final String ID = "player_switch_hotbar_slot_post";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PlayerSwitchHotbarSlotPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
