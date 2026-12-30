package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `player` stares at `enderman` (NeoForge's `EndermanAngerEvent`, at the end of `Enderman.isBeingStaredBy`): the look is within the enderman's cone, in line of sight, and no carved pumpkin hides the face. Asked each time the enderman's goals check the stare: to get angry, to freeze while looked at and to teleport away up close. Set `cancel` and that stare doesn't count. Server-side.
 */
public final class EndermanAnger {
    public static final String ID = "enderman_anger";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private EndermanAnger() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
