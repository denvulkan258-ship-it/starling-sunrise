package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `BlockItem.mustSurvive`: whether placing this item must pass the block's `can_survive` predicate in the final `BlockItem.canPlace` check. Asked on both sides after placement state selection, with a read-only level host. Standing/wall items select candidates using unconditional survival checks and their own placement-state override; this hook does not skip them. `Some(false)` skips survival only, not replaceability, bounds or entity obstruction. `Some(true)` requires survival. `None` keeps vanilla's requirement (false for scaffolding, true for other block items). Dispatch is by `item` id; this event has no held-stack components.
 */
@SideAnnotation(Side.BOTH)
public interface MustSurvive {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void mustSurvive(java.lang.String item, java.util.Optional<java.lang.Boolean> answer, CallbackInfo ci);
}