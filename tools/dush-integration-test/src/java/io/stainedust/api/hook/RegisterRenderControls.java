package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Claim at client registration that this enabled mod provides render controls, by pushing `()` onto `event.providers`. Saved non-vanilla render overrides (`sunrise-graphics.txt` and extended render distance) apply only when at least one enabled mod answers this hook, before the worker pool and renderer are created; otherwise engine defaults apply. Answering the hook is the claim.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterRenderControls {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerRenderControls(java.util.List<java.lang.Object> providers, CallbackInfo ci);
}