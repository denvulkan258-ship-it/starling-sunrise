package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `PlayerFlyableFallEvent`: server player `player` (`name`) landed after falling `distance` blocks at damage multiplier `multiplier` while allowed to fly (a creative or spectator player walking), so `Player.causeFallDamage` returned early and nothing was hurt. Listen only. Once for each landing, after the fall's block reaction. The player's state is swapped in. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerFlyableFall {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerFlyableFall(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.String name, java.lang.Double distance, java.lang.Float multiplier, CallbackInfo ci);
}