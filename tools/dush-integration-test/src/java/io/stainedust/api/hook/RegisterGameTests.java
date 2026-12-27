package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register namespaced test functions before the world's test definitions load. Each function runs with a ServerHost once per attempt in the real test level. The runner retains ownership of retries, timeout and completion. A listener that panics or incurs a phase refusal publishes neither its definitions nor its functions.
 */
@SideAnnotation(Side.SERVER)
public interface RegisterGameTests {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerGameTests(java.lang.Object functions, CallbackInfo ci);
}