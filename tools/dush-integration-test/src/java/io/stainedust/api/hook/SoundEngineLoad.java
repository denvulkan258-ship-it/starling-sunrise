package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The sound engine opened its output (`SoundEngineLoadEvent`): once at window start, after each resource reload (with the `context` of the new resource generation) and when the output device changes. Nothing fires with no sound output (no device, or audio turned off). Client-side only.
 */
@SideAnnotation(Side.CLIENT)
public interface SoundEngineLoad {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void soundEngineLoad(CallbackInfo ci);
}