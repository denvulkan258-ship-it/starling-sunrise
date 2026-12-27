package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A crop-like block at `pos` is about to grow on a random tick (NeoForge's `CropGrowEvent.Pre`): crops, stems, nether wart, cocoa, sweet berries and bamboo at their own position; cactus and chorus flowers at the block above; sugar cane at its own position; kelp, weeping and twisting vines and cave vines at the block they grow into. `state` is the growing block. Leave `result` at `Default` for vanilla's own chance, or set `True` to grow now or `False` to stop it (`DO_NOT_GROW`). Vanilla's random roll is drawn either way, in vanilla's order. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface CropGrowPre {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void cropGrowPre(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Object result, CallbackInfo ci);
}