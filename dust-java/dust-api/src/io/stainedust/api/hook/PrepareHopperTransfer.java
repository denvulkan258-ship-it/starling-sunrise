package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A hopper at `pos` began an item transfer attempt. This runs after its cooldown and enabled checks, before pushing or pulling any items. Server-side, including the single-player server.
 */
public final class PrepareHopperTransfer {
    public static final String ID = "prepare_hopper_transfer";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PrepareHopperTransfer() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
