package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Asked on the client for the non-air, visible block being hit, after its optional hit sound and before any outline sampling. Return `Flow::Cancel` to replace or omit the crumb, or `Flow::Continue` for the normal crumb (even if the state normally suppresses terrain particles). The supplied face is the one being hit. `random` is the level's random, also used by a call to `LevelRef::add_breaking_particles` during this callback.
 */
@SideAnnotation(Side.CLIENT)
public interface AddHitEffects {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void addHitEffects(java.lang.Object level, java.lang.Object state, java.lang.Object pos, java.lang.Object face, java.lang.Object random, java.lang.Boolean cancel, CallbackInfo ci);
}