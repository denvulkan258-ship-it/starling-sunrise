package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `PlayerWakeUpEvent`: a server player is getting out of the bed at `pos` (`Player.stopSleepInBed`), heard first, while they still read as sleeping there. `wake_immediately` is vanilla's flag for skipping the wake-up fade: generic stop-sleeping, death and bed-missing wakes pass true; morning, explicit leave and bed-rule refusal pass false. `update_level` is false for morning, true for those individual wakes.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerBedLeave {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerBedLeave(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.Boolean wakeimmediately, java.lang.Boolean updatelevel, CallbackInfo ci);
}