package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `player` (`name`) changed dimension (NeoForge's `PlayerChangedDimensionEvent`): `from` and `to` are dimension ids (`minecraft:overworld`, `minecraft:the_nether`, `minecraft:the_end`). Fires once a cross-dimension teleport lands: a Nether or End portal (including travel on a vehicle and later End portal exits), or a command such as `/execute in ... run tp`. The destination level is in place and the player's state is swapped in, so `host.players().acting_player()` and `PlayerRef::tell` reach them. Runs on the logical server, not the client. Does not fire for a move within a level, a player who leaves before arrival, or a replacement created by respawn, even in another level. Use `player_respawned` for respawns after death or after the End credits.
 */
public final class PlayerChangedDimension {
    public static final String ID = "player_changed_dimension";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerChangedDimensionEvent";

    private PlayerChangedDimension() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
