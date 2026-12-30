package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A connected `player` sent a play-phase pong (`ServerCommonPacketListenerImpl.handlePong`). Runs on the server thread at the packet's turn in that connection's inbox. `name` is the player's profile name; `id` is the signed 32-bit value the client sent. Unsolicited and repeated IDs are reported as-is: an ID does not prove the client answered a particular `PlayerRef::send_ping`. This notice is not cancellable and does not affect keep-alive latency. Configuration and status traffic do not fire it. Each listener gets its own event.
 */
public final class PlayerPong {
    public static final String ID = "player_pong";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerPongEvent";

    private PlayerPong() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
