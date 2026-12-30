package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `CampfireBlock.isSmokeSource` on both sides for the block `state` under a campfire, as the campfire is placed or the block under it changes: `Some(true)` for your own blocks makes the campfire a signal fire whose smoke rises higher, as over a hay bale. The level is read-only. The client asks during placement prediction. `None` keeps vanilla's hay-bale check; `Some(false)` overrides it.
 */
public final class SmokeSource {
    public static final String ID = "smoke_source";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private SmokeSource() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
