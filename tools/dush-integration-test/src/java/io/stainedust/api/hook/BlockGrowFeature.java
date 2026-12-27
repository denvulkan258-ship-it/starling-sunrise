package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A sapling, azalea, mushroom or fungus at `pos` is about to grow into the configured `feature`, `None` when vanilla has none to place (a lone dark oak sapling). Set `cancel`, or `feature` to `None`, to keep the block; set `feature` to another key to grow that one. Server-side. Draw from the level's live stream with `host.with_random(|rng| rng.next_int_bound(bound))`.
 */
@SideAnnotation(Side.SERVER)
public interface BlockGrowFeature {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void blockGrowFeature(java.lang.Object dimension, java.lang.Object pos, java.util.Optional<java.lang.String> feature, java.lang.Boolean cancel, CallbackInfo ci);
}