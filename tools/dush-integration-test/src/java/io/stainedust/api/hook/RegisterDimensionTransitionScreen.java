package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register loading-screen factories once at client startup (NeoForge's `RegisterDimensionTransitionScreenEvent`). Each mod receives an empty batch. Conditional pairs take priority over incoming, then outgoing. The first valid factory for a key wins. Unmatched travel, login and death use vanilla for a new screen. The client keeps whichever presentation is already open on an in-place load update.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterDimensionTransitionScreen {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerDimensionTransitionScreen(java.util.List<java.lang.Object> screens, CallbackInfo ci);
}