package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An experience orb looks for a player to follow (NeoForge's `XpOrbTargetingEvent`, `ExperienceOrb.followNearbyPlayer`), on a server. `following` starts as the default: the nearest living player within `scan_distance` (8) blocks who isn't a spectator, or `None`. Set another player, or `None` to follow no one. The orb only goes for a living player who isn't a spectator, in its level, and only moves once they are within 8 blocks. Sunrise looks again on every orb tick (vanilla keeps the player it follows while they stay within 8 blocks), so this is asked every tick for each orb: answer fast.
 */
@SideAnnotation(Side.SERVER)
public interface XpOrbTargeting {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void xpOrbTargeting(java.lang.Object orb, java.lang.Double scandistance, java.util.Optional<java.lang.Object> following, CallbackInfo ci);
}