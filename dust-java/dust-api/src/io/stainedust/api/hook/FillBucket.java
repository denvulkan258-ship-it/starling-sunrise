package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player fills an empty bucket (`stack`) at `pos`: `BucketItem.use`'s pickup branch, once `Level.mayInteract` allows it and before `BucketPickup.pickupBlock`. Set `canceled` and the bucket does nothing. Emptying a bucket is `bucket_empty`'s moment, not this one. Server-side, for every player of the world (`host.players().acting_player()` says who).
 */
public final class FillBucket {
    public static final String ID = "fill_bucket";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:FillBucketEvent";

    private FillBucket() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
