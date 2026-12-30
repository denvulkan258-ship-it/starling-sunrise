package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `player` (`name`) joined the game (NeoForge's `PlayerLoggedInEvent`): placed in the world and listed in `host.players().server_players()`, so `PlayerRef::send_payload` reaches them. Once a join, with no player's state swapped in. Server-side.
 */
public final class PlayerLoggedIn {
    public static final String ID = "player_logged_in";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerLoggedInEvent";

    private PlayerLoggedIn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
