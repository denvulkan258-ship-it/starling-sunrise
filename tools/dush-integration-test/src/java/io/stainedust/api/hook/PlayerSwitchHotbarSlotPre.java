package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `PlayerSwitchHotbarSlotEvent.Pre`: a server player is switching from hotbar slot `old_slot` to `new_slot` (0 to 8), after the slot range check and before the selected slot changes. Fired only when the slot differs. The player's state is not swapped in. Set `cancel` to keep the old slot; the client is sent that slot again, and `player_switch_hotbar_slot_post` doesn't fire.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerSwitchHotbarSlotPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerSwitchHotbarSlotPre(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.Integer oldslot, java.lang.Integer newslot, java.lang.Boolean cancel, CallbackInfo ci);
}