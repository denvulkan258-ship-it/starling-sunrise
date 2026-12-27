package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `PlayerSwitchHotbarSlotEvent.Post`: a server player switched from hotbar slot `old_slot` to `new_slot` (0 to 8), after the selected slot changed and a main-hand item use stopped. Fired only when the slot differs and `player_switch_hotbar_slot_pre` didn't cancel it. The player's state is not swapped in.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerSwitchHotbarSlotPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerSwitchHotbarSlotPost(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.Integer oldslot, java.lang.Integer newslot, CallbackInfo ci);
}