package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `CanContinueSleepingEvent`: a sleeping living entity's check that it may go on sleeping, run each tick for a server player the dead and health checks would not already wake, and for a sleeping villager or wandering trader. `entity` is its UUID, `name` a player's name (empty for a mob) and `kind` its type (`minecraft:player`). `problem` is what vanilla found (`getProblem`): `NotPossibleHere` when the bed at `pos` is gone, `NotPossibleNow` when a player's bed rule no longer lets them sleep (daytime), none when nothing is wrong. `may_continue` starts empty, meaning `problem.is_none()` (`mayContinueSleeping`); set it `Some(true)` to keep them asleep, `Some(false)` to wake them. The player's state is not swapped in on a guest tick.
 */
@SideAnnotation(Side.SERVER)
public interface CanContinueSleeping {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void canContinueSleeping(java.math.BigInteger entity, java.lang.String name, java.lang.String kind, java.lang.Object pos, java.util.Optional<java.lang.Object> problem, java.util.Optional<java.lang.Boolean> maycontinue, CallbackInfo ci);
}