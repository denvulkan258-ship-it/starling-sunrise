package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server entity is about to be placed by `/spreadplayers` (NeoForge's `EntityTeleportEvent.SpreadPlayersCommand`, vanilla's `SpreadPlayersCommand.setPlayerPositions`): once per entity, after the spread worked out its spot. `entity` is its network id, `player` its UUID (None for a non-player), `from` where it stands and `target` the spot. A mod may move `target` (a value that is not a number is ignored). Canceling leaves the entity where it is; the spread's other entities, its random draws and its feedback are unchanged.
 */
public final class SpreadPlayersTeleport {
    public static final String ID = "spread_players_teleport";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:SpreadPlayersTeleportEvent";

    private SpreadPlayersTeleport() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
