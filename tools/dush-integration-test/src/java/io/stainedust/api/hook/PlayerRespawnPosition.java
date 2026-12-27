package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `PlayerRespawnPositionEvent`: where `player` respawns, once the server has found it: the bed or anchor they stand up at (facing it), or the world spawn's free column. `original_level` and `original_position` are that point; `missing_respawn_block` says the bed or anchor was gone, so the player came back at the world spawn. Change `level`, `position`, `yaw` and `pitch` to choose their final destination; no preliminary placement is made. `copy_original_spawn_position` (default: the block wasn't missing) says whether they keep their respawn point. Runs on the removed original player, before `player_clone` and placement. To change the point copied for future respawns, call `event.player.set_respawn_config(host, ...)` here, even on death, and set `copy_original_spawn_position` to true. This does not change the current destination. `from_end_fight` is true for the respawn after the End credits, false for death. An ordinary End portal teleport does not run this hook. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerRespawnPosition {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerRespawnPosition(java.lang.Object player, java.lang.Object originallevel, java.lang.Object originalposition, java.lang.Boolean missingrespawnblock, java.lang.Boolean fromendfight, java.lang.Object level, java.lang.Object position, java.lang.Float yaw, java.lang.Float pitch, java.lang.Boolean copyoriginalspawnposition, CallbackInfo ci);
}