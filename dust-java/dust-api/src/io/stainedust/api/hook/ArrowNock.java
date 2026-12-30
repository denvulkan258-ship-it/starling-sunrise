package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player is about to nock `bow` with `hand` (`BowItem.use`, NeoForge's `ArrowNockEvent`): `has_ammo` is whether `getProjectile` found ammunition or the player is in creative. Set `cancel` to fail the use.
 */
public final class ArrowNock {
    public static final String ID = "arrow_nock";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ArrowNockEvent";

    private ArrowNock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
