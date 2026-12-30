package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * After a player's tick on both logical sides (NeoForge 26.3 `PlayerTickEvent.Post`). Non-cancellable. On the client, fires through death tick 20, but not after the local player is removed. `player` is the same identity as in `player_tick_pre`; on the server their state is acting. Runs after body work and server-side item, arrow and XP pickups, so reads see the completed tick. Client reads see only the state available to that client, not future server updates. On the server, neither player tick hook fires for a spectator whose bounds touch an unloaded chunk; that player's body tick is skipped.
 */
public final class PlayerTickPost {
    public static final String ID = "player_tick_post";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PlayerTickPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
