package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before a player's tick on both logical sides (NeoForge 26.3 `PlayerTickEvent.Pre`). Non-cancellable. On the client, fires through death tick 20, but not after the local player is removed. `player` identifies the ticked player; on the server their state is acting. Fires before sleep, cooldowns and body work. Players still tick under `/tick freeze`, but not while the level is paused. On the server, neither player tick hook fires for a spectator whose bounds touch an unloaded chunk; that player's body tick is skipped.
 */
public final class PlayerTickPre {
    public static final String ID = "player_tick_pre";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PlayerTickPre() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
