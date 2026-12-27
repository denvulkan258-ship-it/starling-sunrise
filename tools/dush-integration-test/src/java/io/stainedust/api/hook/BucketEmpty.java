package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player empties a bucket at `pos` (`fluid`: `minecraft:water`, `minecraft:lava`, `minecraft:powder_snow`; a fish or axolotl bucket empties `minecraft:water`): where `BucketItem.use` has found the block the fluid goes into and the player may build there, right before it is placed. Set `cancel` and nothing is poured and the bucket stays full. The player's state is swapped in, so `PlayerRef::tell` answers them. Only for guests of a server. Not heard: a dispenser, a cauldron, and a fluid a block places itself.
 */
@SideAnnotation(Side.SERVER)
public interface BucketEmpty {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void bucketEmpty(java.math.BigInteger player, java.lang.String name, java.lang.Object pos, java.lang.String fluid, java.lang.Boolean cancel, CallbackInfo ci);
}