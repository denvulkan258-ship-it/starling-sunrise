package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `PlayerRespawnPositionEvent`: where `player` respawns, once the server has found it: the bed or anchor they stand up at (facing it), or the world spawn's free column. `original_level` and `original_position` are that point; `missing_respawn_block` says the bed or anchor was gone, so the player came back at the world spawn. Change `level`, `position`, `yaw` and `pitch` to choose their final destination; no preliminary placement is made. `copy_original_spawn_position` (default: the block wasn't missing) says whether they keep their respawn point. Runs on the removed original player, before `player_clone` and placement. To change the point copied for future respawns, call `event.player.set_respawn_config(host, ...)` here, even on death, and set `copy_original_spawn_position` to true. This does not change the current destination. `from_end_fight` is true for the respawn after the End credits, false for death. An ordinary End portal teleport does not run this hook. Server-side.
 */
public final class PlayerRespawnPosition {
    public static final String ID = "player_respawn_position";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerRespawnPositionEvent";

    private PlayerRespawnPosition() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
