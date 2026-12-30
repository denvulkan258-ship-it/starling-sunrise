package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The End's dragon fight was won: its own dragon died, by its death animation or `/kill` (`EnderDragonFight.setDragonKilled`), on the server. Asked on every win, after the exit portal was activated and the next gateway placed, before the egg and before the fight is marked won. `level` is the End, `egg_pos` the top of the podium's column on the `MOTION_BLOCKING` heightmap (`LevelReader.getHeightmapPos`), where vanilla puts the egg, and `previously_won` whether a dragon of this fight was killed before. Vanilla places the egg on the first win only. Answer `Some(true)` to place a dragon egg at `egg_pos` (`setBlockAndUpdate`), `Some(false)` to place none, or `None` to leave it to the next listener and then to vanilla. A refused block write is not retried, and the win is recorded either way. The host is read-only. NeoForge has no such event.
 */
public final class DragonFightWon {
    public static final String ID = "dragon_fight_won";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private DragonFightWon() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
