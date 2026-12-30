package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A recipe is about to be unlocked for a server player. Set `cancel` to keep it locked. The player's state is not swapped in. Server-side.
 */
public final class PlayerRecipeDiscovered {
    public static final String ID = "player_recipe_discovered";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerRecipeDiscoveredEvent";

    private PlayerRecipeDiscovered() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
