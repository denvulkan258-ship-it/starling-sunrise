package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server lightning bolt is about to be created. `cause` is `weather`, `trident`, `command` or `mod` (a native mod's `strike_lightning`); `player` is the responsible player when known. A bolt a monster spawner makes from its spawn data does not fire it. Set `cancel` to prevent the bolt and its effects.
 */
public final class LightningStrike {
    public static final String ID = "lightning_strike";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LightningStrikeEvent";

    private LightningStrike() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
