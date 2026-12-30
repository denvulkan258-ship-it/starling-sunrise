package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A client stopped tracking an entity (NeoForge's `PlayerEvent.StopTracking`, posted at the end of `ServerEntity.removePairing`): `entity` went out of range, left the level or died, or `player` (`name`) left, changed level or respawned, which stops everything they tracked. `entity`, `uuid` and `kind` are as `player_start_tracking` told, once for each start; the player no longer counts as tracking it. A stop of the tracking pass is heard right after the removal packet, and what a listener sends the player reaches it after that removal. A leaving player's stops come after `player_logged_out`; those of a respawn or a level change, which send their own removals, at the next tracking pass. The entity is not necessarily still there, and a player who left is gone. As in `player_start_tracking`, the engine is walking its tracker: don't spawn, remove or teleport entities from here. No player's state is swapped in. Server-side.
 */
public final class PlayerStopTracking {
    public static final String ID = "player_stop_tracking";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerStopTrackingEvent";

    private PlayerStopTracking() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
