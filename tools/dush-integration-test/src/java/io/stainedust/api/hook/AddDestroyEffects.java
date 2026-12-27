package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Asked on the client before a non-air state's destruction debris. `state` is the destroyed state, not what the client now sees at `pos`; an invisible state can still be asked. Return `Flow::Cancel` to replace or omit the burst, or `Flow::Continue` for the normal burst (even if the state normally suppresses terrain particles). The break sound is independent. `random` is the client level's random.
 */
@SideAnnotation(Side.CLIENT)
public interface AddDestroyEffects {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void addDestroyEffects(java.lang.Object level, java.lang.Object state, java.lang.Object pos, java.lang.Object random, java.lang.Boolean cancel, CallbackInfo ci);
}