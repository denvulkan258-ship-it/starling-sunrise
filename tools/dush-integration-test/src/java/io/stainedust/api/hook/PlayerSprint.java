package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player's sprint started or stopped: their client sent `START_SPRINTING` or `STOP_SPRINTING` (the sprint key, a double tap forward, or letting go) and the server's player is now `sprinting` (vanilla's `setSprinting` in `handlePlayerCommand`). Heard only when it changes. It cannot be stopped, and it hears what the client asks, not what the server does: a sprint that ends by itself (a hit's knockback, hunger, a wall) is not reported. The player's state is swapped in, so the helpers and `PlayerRef::tell` work. Once for each change, on a server.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerSprint {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerSprint(java.math.BigInteger player, java.lang.String name, java.lang.Boolean sprinting, CallbackInfo ci);
}