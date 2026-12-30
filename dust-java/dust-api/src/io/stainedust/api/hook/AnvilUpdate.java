package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An anvil at `pos` made vanilla's result with a left input, for `player` (UUID) and `player_entity_id` (`AnvilUpdateEvent`, matching NeoForge `AnvilMenu.createResult` / `CommonHooks.onAnvilUpdate`), live on every `createResult` with no answer cache: `inputs` lends the stacks, rename text and vanilla result; `edits` starts with `Keep` and vanilla's costs. Set an output or edit the costs without changing the inputs. Cancellation clears the result and both costs. An invalid replacement output is logged and ignored (keeping vanilla's output while still applying the cost edits). `edits.xp_cost` stays signed during listener dispatch and clamps to `0` when applied (`AnvilMenu.setCost`). Both sides, including the update after material consumption with the left slot still present. On the server that update observes the player after `AnvilMenu.onTake` has charged the levels. A mod's own anvil menu runs these listeners with `PlayerRef::anvil_update`; a call from inside a listener declines.
 */
public final class AnvilUpdate {
    public static final String ID = "anvil_update";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:AnvilUpdateEvent";

    private AnvilUpdate() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
