package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player put a plant into a flower pot, after the potted block state was stored and the item consumed. `plant` is the item id and `pos` the pot position. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerFlowerPotManipulate {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerFlowerPotManipulate(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.String plant, CallbackInfo ci);
}