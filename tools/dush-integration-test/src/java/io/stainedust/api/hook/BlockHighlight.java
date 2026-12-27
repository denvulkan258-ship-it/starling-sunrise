package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before an eligible targeted block's selection outline is built. Cancel skips only the default block highlight, after normal HUD and game-mode gates.
 */
@SideAnnotation(Side.CLIENT)
public interface BlockHighlight {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void blockHighlight(java.lang.Object pos, java.lang.Object state, java.lang.Float partial, java.lang.Boolean canceled, CallbackInfo ci);
}