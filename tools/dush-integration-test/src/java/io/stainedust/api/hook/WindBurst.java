package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before a wind burst interacts with blocks, `wind_burst(dimension, center, blocks)` receives the shuffled candidate positions. Remove positions to spare those blocks; entity knockback and the shuffle's random draws are unchanged. Not called when mob_griefing prevents a breeze from interacting with blocks. Bundles need "hooks": @API:wind_burst@.
 */
@SideAnnotation(Side.SERVER)
public interface WindBurst {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void windBurst(java.lang.String dimension, java.lang.Object center, java.util.List<java.lang.Object> blocks, CallbackInfo ci);
}