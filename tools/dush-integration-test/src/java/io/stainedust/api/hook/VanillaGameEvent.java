package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A vanilla game event is about to reach its listeners (NeoForge's `VanillaGameEvent`, vanilla's `Level.gameEvent`): every event, in `dimension`. `event` is its id (`minecraft:step`), `pos` where it happened and `cause` the network id of the entity that caused it (None for none). `affected_state` is the block state the event touched (`GameEvent.Context.affectedState`, with `cause` its `sourceEntity`): the block a player broke or placed, the block a mob stepped on; None where vanilla passes none (`Context.of(entity)`). Canceling keeps the sculk sensors, wardens and allays from hearing it. A stock dispenser publishes fluid pickup before routing the remainder. Inside a transaction, including `fluid_util::dispense_container`, publication waits for the outermost commit. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface VanillaGameEvent {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void vanillaGameEvent(java.lang.String dimension, java.lang.String event, java.lang.Object pos, java.util.Optional<java.lang.Integer> cause, java.util.Optional<java.lang.Object> affectedstate, java.lang.Boolean cancel, CallbackInfo ci);
}