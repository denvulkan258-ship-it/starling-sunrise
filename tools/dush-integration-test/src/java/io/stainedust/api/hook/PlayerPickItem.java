package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player picked an item from a block or entity, before it enters the hotbar. `pos` is zero for an entity; `entity_id` is zero for a block. The player's state is swapped in. Set `cancel` to leave the inventory and client unchanged.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerPickItem {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerPickItem(java.math.BigInteger player, java.lang.String name, java.lang.Boolean fromentity, java.lang.Object pos, java.lang.Integer entityid, java.lang.Boolean cancel, CallbackInfo ci);
}