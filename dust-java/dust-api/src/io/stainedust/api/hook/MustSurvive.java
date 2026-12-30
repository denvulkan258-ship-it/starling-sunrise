package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `BlockItem.mustSurvive`: whether placing this item must pass the block's `can_survive` predicate in the final `BlockItem.canPlace` check. Asked on both sides after placement state selection, with a read-only level host. Standing/wall items select candidates using unconditional survival checks and their own placement-state override; this hook does not skip them. `Some(false)` skips survival only, not replaceability, bounds or entity obstruction. `Some(true)` requires survival. `None` keeps vanilla's requirement (false for scaffolding, true for other block items). Dispatch is by `item` id; this event has no held-stack components.
 */
public final class MustSurvive {
    public static final String ID = "must_survive";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:MustSurviveEvent";

    private MustSurvive() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
