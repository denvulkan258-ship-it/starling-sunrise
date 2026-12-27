package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On an authoritative server, whether the block `state` at `pos`, destroyed by `explosion`, drops (`IBlockExtension.canDropFromExplosion`), asked where `BlockBehaviour.onExplosionHit` asks `Block.dropFromExplosion`. `Some(false)` skips what the drop runs: the block's `spawnAfterBreak` (an infested block's silverfish, an ore's experience) and its loot; `Some(true)` runs them, even for TNT; `None` keeps vanilla's answer, where only TNT drops nothing. The block is removed either way, and a TNT still primes (`TntBlock.wasExploded` is not part of the answer). A panicking part is contained and vanilla's answer is used. The level is read-only. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.SERVER)
public interface CanDropFromExplosion {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void canDropFromExplosion(java.lang.Object pos, java.lang.Object state, java.lang.Object explosion, java.util.Optional<java.lang.Boolean> drops, CallbackInfo ci);
}