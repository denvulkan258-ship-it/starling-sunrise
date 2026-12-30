package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `player` (`name`) left the game (NeoForge's `PlayerLoggedOutEvent`), by any path: a lost connection, a kick, the server stopping or failing. Once for each player `player_logged_in` told of, and also for a kicked fake player without a preceding login. Silent `remove_fake` sends no logout. A real player is still in `host.players().server_players()` at `PlayerList.remove` entry, before their menu closes. A listener's edits persist only on leaves this server saves; a completed proxy hand-over or a crash writes no logout save. Only when the server stops can a player still get a last message. A kicked fake has already left the list and is not saved. Server-side.
 */
public final class PlayerLoggedOut {
    public static final String ID = "player_logged_out";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerLoggedOutEvent";

    private PlayerLoggedOut() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
