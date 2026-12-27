package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The client accepted a play login and initialized its level and player identity (NeoForge's `ClientPlayerNetworkEvent.LoggingIn`). `player_id` is the server's entity ID. Client-side, once per connection, including single player.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientPlayerLoggingIn {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientPlayerLoggingIn(java.lang.Integer playerid, java.math.BigInteger uuid, CallbackInfo ci);
}