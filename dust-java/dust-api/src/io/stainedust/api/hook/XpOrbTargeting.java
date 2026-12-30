package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An experience orb looks for a player to follow (NeoForge's `XpOrbTargetingEvent`, `ExperienceOrb.followNearbyPlayer`), on a server. `following` starts as the default: the nearest living player within `scan_distance` (8) blocks who isn't a spectator, or `None`. Set another player, or `None` to follow no one. The orb only goes for a living player who isn't a spectator, in its level, and only moves once they are within 8 blocks. Sunrise looks again on every orb tick (vanilla keeps the player it follows while they stay within 8 blocks), so this is asked every tick for each orb: answer fast.
 */
public final class XpOrbTargeting {
    public static final String ID = "xp_orb_targeting";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:XpOrbTargetingEvent";

    private XpOrbTargeting() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
