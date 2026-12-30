package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player's client started (`flying`) or stopped flying (vanilla's `handlePlayerAbilities`, which honours it only for a player who may fly: creative or spectator), heard once for each change, on a server, with the player's state swapped in, so `PlayerRef::tell` and the other helpers reach them. The player is already flying or not as asked, as vanilla leaves them; set `cancel` to refuse it: they keep the state they had and the server sends their abilities back, as vanilla does for what it refuses, so the client lands or flies again. Only what a client asks for is heard: not the flight a game-mode change starts or ends (`/gamemode`), and not a LAN host's own player.
 */
public final class PlayerToggleFlight {
    public static final String ID = "player_toggle_flight";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerToggleFlightEvent";

    private PlayerToggleFlight() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
