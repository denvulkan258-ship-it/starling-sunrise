package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 */
@SideAnnotation(Side.BOTH)
public interface RenderLevelStageContext {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void renderLevelStageContext(CallbackInfo ci);
}