package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player or fox that ate chorus fruit (or another item with the `teleport_randomly` consume effect) is about to try a random spot (NeoForge's `EntityTeleportEvent.ItemConsumption`, vanilla's `TeleportRandomlyConsumeEffect.apply`): once per attempt (up to 16), after they stopped riding. `from` is their feet, `target` the spot drawn; a mod may move it (its y kept inside the level's height, a value that is not a number ignored), and the game still looks down from it for ground it may land on. Canceling ends the effect: no teleport and no more attempts. `consumer` names the living actor through its handle. `consumed` is the stack captured before consumption, including its count and components; it is not reread from the hand after listener writes. A player's state is swapped in (`host.players().acting_player()`). A fox's callback has the full server host before its living AI/movement step and before the next mob ticks. Listener writes survive; changing the consumer's item, position or eligibility refuses the captured effect instead of overwriting that write. Cancellation still finishes consumption. A consumed stack the API can't carry (a saved item whose id isn't registered) isn't heard: the listeners aren't called for that consumption and the teleport goes on as vanilla's.
 */
public final class ItemConsumptionTeleport {
    public static final String ID = "item_consumption_teleport";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ItemConsumptionTeleportEvent";

    private ItemConsumptionTeleport() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
