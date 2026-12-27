package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `BlockState.hasAnalogOutputSignal`: set `output` for a block of yours that comparators read (how full or far along it is, as a composter's level), so they ask `analog_output`. Asked from inside the level's update: answer from `state` alone. Authoritative servers only.
 */
@SideAnnotation(Side.SERVER)
public interface HasAnalogOutput {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void hasAnalogOutput(java.lang.Object state, java.lang.Boolean output, CallbackInfo ci);
}