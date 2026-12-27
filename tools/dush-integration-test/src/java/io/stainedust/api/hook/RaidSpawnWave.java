package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A raid wave has been spawned at `pos`; `wave` is its one-based wave number and `raiders` counts the raiders, not the mobs they ride.
 */
@SideAnnotation(Side.SERVER)
public interface RaidSpawnWave {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void raidSpawnWave(java.lang.Integer raid, java.lang.Object pos, java.lang.Integer wave, java.lang.Object raiders, CallbackInfo ci);
}