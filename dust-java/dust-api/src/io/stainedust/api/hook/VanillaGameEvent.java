package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A vanilla game event is about to reach its listeners (NeoForge's `VanillaGameEvent`, vanilla's `Level.gameEvent`): every event, in `dimension`. `event` is its id (`minecraft:step`), `pos` where it happened and `cause` the network id of the entity that caused it (None for none). `affected_state` is the block state the event touched (`GameEvent.Context.affectedState`, with `cause` its `sourceEntity`): the block a player broke or placed, the block a mob stepped on; None where vanilla passes none (`Context.of(entity)`). Canceling keeps the sculk sensors, wardens and allays from hearing it. A stock dispenser publishes fluid pickup before routing the remainder. Inside a transaction, including `fluid_util::dispense_container`, publication waits for the outermost commit. Server-side.
 */
public final class VanillaGameEvent {
    public static final String ID = "vanilla_game_event";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:VanillaGameEventEvent";

    private VanillaGameEvent() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
