package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * On an authoritative server, whether the block `state` at `pos`, destroyed by `explosion`, drops (`IBlockExtension.canDropFromExplosion`), asked where `BlockBehaviour.onExplosionHit` asks `Block.dropFromExplosion`. `Some(false)` skips what the drop runs: the block's `spawnAfterBreak` (an infested block's silverfish, an ore's experience) and its loot; `Some(true)` runs them, even for TNT; `None` keeps vanilla's answer, where only TNT drops nothing. The block is removed either way, and a TNT still primes (`TntBlock.wasExploded` is not part of the answer). A panicking part is contained and vanilla's answer is used. The level is read-only. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
public final class CanDropFromExplosion {
    public static final String ID = "can_drop_from_explosion";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:CanDropFromExplosionEvent";

    private CanDropFromExplosion() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
