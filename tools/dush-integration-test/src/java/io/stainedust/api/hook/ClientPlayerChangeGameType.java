package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `ClientPlayerChangeGameTypeEvent`: observe any `PlayerInfo` game type change before the new mode is stored and after `LocalPlayer.onGameModeChanged` runs. `player_id` is `Some` when the profile has a player entity in the client level.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientPlayerChangeGameType {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientPlayerChangeGameType(java.util.Optional<java.lang.Integer> playerid, java.math.BigInteger playeruuid, java.lang.Integer currentgametype, java.lang.Integer newgametype, CallbackInfo ci);
}