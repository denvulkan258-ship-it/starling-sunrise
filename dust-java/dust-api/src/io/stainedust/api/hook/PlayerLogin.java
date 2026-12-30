package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player whose login the server has accepted (NeoForge's `PlayerNegotiationEvent` stage): the name, whitelist, ban and server-full checks have passed and the player holds a place, but their saved state is not loaded and they are not placed in a level yet. Set `cancel` to refuse them: they are disconnected with `reason` (a plain "Disconnected" if it is left unset) and nothing else of the join (the join message, `player_logged_in`) happens. Once for each player who joins, on a server. The player is not placed yet and their client has no world to show a message in, so no player's state is swapped in and `PlayerRef::tell` reaches nobody: the refusal `reason` is the answer. The checks that need no mod (name, whitelist, bans, a full server, the proxy's forwarding) refuse earlier, on the connection, and this hook does not hear those players.
 */
public final class PlayerLogin {
    public static final String ID = "player_login";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerLoginEvent";

    private PlayerLogin() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
