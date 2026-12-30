package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The experience orb `into` (`into_value` points, `into_count` orbs) is about to take `from` (`from_value` points, `from_count` orbs) in, after `experience_orb_can_merge` said yes (`from` is 0 and `from_count` 1 for a new orb that is spawning). Set `canceled` to stop it: both orbs stay, and a spawning orb tries the next orb in reach, then spawns on its own. Left alone, `into` adds `from`'s count, as vanilla does. A mod that narrows `into` via `host.entity(into)` and `host.experience_orb(entity)` and writes its value or count with `ExperienceOrbRef::set_value` / `set_count` here makes that write the merged orb: `from` is taken in without adding its count, so `into_value = 11, into_count = 1` pays 11 once. The merge is refused, and `into` put back as it was (value, count and age), when `from` has changed or left reach by the time the merge applies. A merge whose count would pass `i32::MAX` (`ExtraCodecs.POSITIVE_INT`) is refused the same way. A write the listener made to `from` itself is not undone. Server-side.
 */
public final class ExperienceOrbMerge {
    public static final String ID = "experience_orb_merge";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ExperienceOrbMergeEvent";

    private ExperienceOrbMerge() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
