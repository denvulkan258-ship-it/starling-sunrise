package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A connected `player` sent a play-phase pong (`ServerCommonPacketListenerImpl.handlePong`). Runs on the server thread at the packet's turn in that connection's inbox. `name` is the player's profile name; `id` is the signed 32-bit value the client sent. Unsolicited and repeated IDs are reported as-is: an ID does not prove the client answered a particular `PlayerRef::send_ping`. This notice is not cancellable and does not affect keep-alive latency. Configuration and status traffic do not fire it. Each listener gets its own event.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerPong {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerPong(java.lang.Object player, java.lang.String name, java.lang.Integer id, CallbackInfo ci);
}