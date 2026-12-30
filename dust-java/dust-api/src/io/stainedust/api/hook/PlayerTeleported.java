package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player a command teleported (NeoForge's `EntityTeleportEvent`, for a player): `/tp` and `/teleport`, inside their level or into another one. `from` and `to` are their feet before and after, `dimension` the level they are in now. Heard after the move has reached the player's state and their client (an inter-level teleport: when the new level is entered, before it has loaded around them), so it cannot stop it. The player's state is swapped in, so the helpers that read the acting player and `PlayerRef::tell` work. Once for each teleported player, on a server. Ender pearls and chorus fruit have their own hooks; a spectator's teleport menu is not heard yet; portals and respawns are not teleports here.
 */
public final class PlayerTeleported {
    public static final String ID = "player_teleported";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerTeleportedEvent";

    private PlayerTeleported() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
