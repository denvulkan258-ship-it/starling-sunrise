package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether the experience orb `into` takes the orb `from` in (vanilla's `ExperienceOrb.canMerge`): the same value, and ids a multiple of 40 apart. Asked for each pair whose boxes meet, when an orb spawns (`tryMergeToExisting`: `from` is 0, the new orb isn't an entity yet, and only `from_value` is known) and every 20 ticks as an orb scans for neighbours (`scanForMerges`). `can_merge` holds vanilla's answer; change it either way. A merged orb counts as `count` orbs of `into`'s value, so forcing orbs of different values together drops points unless the mod raises `into`'s value with `ExperienceOrbRef::set_value` in `experience_orb_merge`. Server-side.
 */
public final class ExperienceOrbCanMerge {
    public static final String ID = "experience_orb_can_merge";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ExperienceOrbCanMergeEvent";

    private ExperienceOrbCanMerge() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
