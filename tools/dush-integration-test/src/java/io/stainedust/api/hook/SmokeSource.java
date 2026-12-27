package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `CampfireBlock.isSmokeSource` on both sides for the block `state` under a campfire, as the campfire is placed or the block under it changes: `Some(true)` for your own blocks makes the campfire a signal fire whose smoke rises higher, as over a hay bale. The level is read-only. The client asks during placement prediction. `None` keeps vanilla's hay-bale check; `Some(false)` overrides it.
 */
@SideAnnotation(Side.BOTH)
public interface SmokeSource {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void smokeSource(java.lang.Object dimension, java.lang.Object state, java.util.Optional<java.lang.Boolean> smoke, CallbackInfo ci);
}