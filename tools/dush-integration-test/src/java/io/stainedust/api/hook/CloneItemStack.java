package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `IBlockExtension.getCloneItemStack`, asked by `ServerGamePacketListenerImpl.handlePickItemFromBlock` on the server. `player` is the requesting player, available for reads through the Host. `include_data` is true for a creative player picking with Ctrl. The request carries no client hit face. Leave `stack` unset to keep the game's item. Creative breaking, such as a beehive's `playerWillDestroy`, does not ask this query.
 */
@SideAnnotation(Side.SERVER)
public interface CloneItemStack {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void cloneItemStack(java.lang.Object dimension, java.lang.Object pos, java.lang.String block, java.lang.Object state, java.lang.Boolean includedata, java.lang.Object player, java.util.Optional<java.lang.Object> stack, CallbackInfo ci);
}