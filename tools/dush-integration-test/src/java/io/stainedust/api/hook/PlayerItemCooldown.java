package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An item cooldown is about to start for a server player. `item` is the item id and `ticks` its duration. The player's state is not swapped in. Set `cancel` to skip starting the cooldown. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerItemCooldown {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerItemCooldown(java.math.BigInteger player, java.lang.String name, java.lang.String item, java.lang.Integer ticks, java.lang.Boolean cancel, CallbackInfo ci);
}