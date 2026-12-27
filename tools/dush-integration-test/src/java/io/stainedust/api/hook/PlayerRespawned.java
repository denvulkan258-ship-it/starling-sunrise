package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `player` (`name`) respawned (NeoForge's `PlayerRespawnEvent`): at the end of `PlayerList.respawn`, after placement and initial synchronization, with the replacement in scope. `end_conquered` is true after the End credits (the player keeps health, food and experience), false after death. An ordinary End portal teleport does not fire this hook. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerRespawned {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerRespawned(java.math.BigInteger player, java.lang.String name, java.lang.Boolean endconquered, CallbackInfo ci);
}