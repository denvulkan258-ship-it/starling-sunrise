package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The mob's mod brain behaviors, joined into the species' brain beside vanilla's (#824): built wherever the brain is built — its first tick and every rebuild — started and stopped in `Brain.tick`'s order, fresh state each build, nothing saved. Branch on the mob with `event.behaviors.mob()`. Staged where the brain is constructed or rebuilt (or at construction for species with no brain, where adds refuse with [`BehaviorRefusal::NoBrain`]) and dispatched with a scoped server host at the owning server boundary; the listener's transactional writes and the staged behaviors apply to the original brain together, refusing without recomputing if the mob or its brain changed while listeners ran. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface RegisterBehaviors {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerBehaviors(java.lang.Object behaviors, CallbackInfo ci);
}