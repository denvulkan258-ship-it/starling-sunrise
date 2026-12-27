package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `PlayerSetSpawnEvent`: a server player's respawn point is about to be set (`ServerPlayer.setRespawnPosition`), once for each call vanilla makes: every sleep in a bed (the same bed too, which refreshes its angle), an anchor that is a new point, `/spawnpoint`, and the copy to the replacement after `player_clone` when `player_respawn_position` allows copying (by default unless the saved block was missing). `pos` is the block position and `dimension` its level; `pos` is none when no point is set. `forced` is `/spawnpoint`'s flag. Cancel to keep the current point, including a point already set on the replacement by a clone listener. `player_entity_id` is the server's entity id for the player. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerSetSpawn {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerSetSpawn(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.String name, java.lang.String dimension, java.util.Optional<java.lang.Object> pos, java.lang.Boolean forced, java.lang.Boolean cancel, CallbackInfo ci);
}