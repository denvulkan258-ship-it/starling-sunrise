package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player's experience points are about to change through `Player.giveExperiencePoints` (NeoForge's `PlayerXpEvent.XpChange`): an orb pickup after mending, an advancement reward, or `/xp add ... points`. Change the signed `amount` (in points) or set `cancel` to give nothing. Experience bottles and furnaces make orbs, so they come through the orb path. Server-side.
 */
public final class PlayerXpChange {
    public static final String ID = "player_xp_change";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerXpChangeEvent";

    private PlayerXpChange() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
