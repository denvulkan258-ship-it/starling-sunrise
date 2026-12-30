package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A dying mob or player `entity` of `kind` is about to drop `original` points of experience; the vanilla conditions have been checked. `attacking_player` is the player who last hurt it, if any. Change `amount` (0 or less drops nothing), or set `cancel` to drop none. A sculk catalyst that takes the experience does not call this. As in NeoForge's `dropAllDeathLoot`, it fires after the loot rolls and just before `living_drops` hears the item list. Server-side.
 */
public final class LivingExperienceDrop {
    public static final String ID = "living_experience_drop";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LivingExperienceDropEvent";

    private LivingExperienceDrop() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
