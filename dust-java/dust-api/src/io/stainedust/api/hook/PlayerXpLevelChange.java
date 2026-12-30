package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player's level is about to change through `Player.giveExperienceLevels`: once per level gained or lost by points, and for the anvil, the enchanting table's debit, `/experience add ... levels` and `PlayerRef::give_levels`. Absolute `setExperienceLevels` writes do not ask. Change `levels`, or set `cancel` to leave the level unchanged. The player's state is swapped in, so `host.players().acting_player()`, `PlayerRef::tell` and the item helpers reach them. Server-side.
 */
public final class PlayerXpLevelChange {
    public static final String ID = "player_xp_level_change";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerXpLevelChangeEvent";

    private PlayerXpLevelChange() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
