package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `PlayerSwitchHotbarSlotEvent.Pre`: a server player is switching from hotbar slot `old_slot` to `new_slot` (0 to 8), after the slot range check and before the selected slot changes. Fired only when the slot differs. The player's state is not swapped in. Set `cancel` to keep the old slot; the client is sent that slot again, and `player_switch_hotbar_slot_post` doesn't fire.
 */
public final class PlayerSwitchHotbarSlotPre {
    public static final String ID = "player_switch_hotbar_slot_pre";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PlayerSwitchHotbarSlotPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
