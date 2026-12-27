package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Veto a predicted client dig after the interaction mapping and vanilla eligibility checks. Auto-tool and mining overlay mods can use this instead of a mining prediction mixin. The snapshot is read-only. A veto skips the new mining operation and preserves any retained dig. Release and correction still perform ordinary cleanup.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientMiningPredict {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void clientMiningPredict(java.lang.Object prediction, java.lang.Boolean canceled, CallbackInfo ci);
}