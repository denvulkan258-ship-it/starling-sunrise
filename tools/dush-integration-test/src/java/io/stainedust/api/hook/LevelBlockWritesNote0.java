package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 */
@SideAnnotation(Side.BOTH)
public interface LevelBlockWritesNote0 {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void levelBlockWritesNote0(CallbackInfo ci);
}