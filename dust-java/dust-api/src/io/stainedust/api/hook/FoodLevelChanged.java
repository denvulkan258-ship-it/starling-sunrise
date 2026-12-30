package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The food level of the server player `player` (`name`) is about to change from `from` to `to` (Bukkit's `FoodLevelChangeEvent`): eating, hunger and saturation effects, the exhaustion that costs a point, starving. Change `to` (kept between 0 and 20; saturation never exceeds it) or set `cancel` to leave the level at `from`, saturation included. Heard once for the change a player's turn made as a whole, so two changes in one tick arrive as one. Not heard: the full food bar a respawn gives, the food a player joins with and the host of a LAN world. The player's state is swapped in, so `host.players().acting_player()`, `PlayerRef::tell` and the item helpers reach them. On a server.
 */
public final class FoodLevelChanged {
    public static final String ID = "food_level_changed";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:FoodLevelChangedEvent";

    private FoodLevelChanged() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
