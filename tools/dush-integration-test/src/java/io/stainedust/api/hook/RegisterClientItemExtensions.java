package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register worn equipment providers on the client, like NeoForge's RegisterClientExtensionsEvent. Each client resource load bakes the requested models and binds the requested atlas sprites before reload listeners apply. Models may use any valid namespace. Draw callbacks borrow the live stack and asset layer and select from those bindings. An ordinary registration error rejects only that call and preserves other successful registrations. A panic discards only that listener's batch. Do not keep references from a discarded batch. Server-only packages cannot listen.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterClientItemExtensions {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerClientItemExtensions(java.lang.Object extensions, CallbackInfo ci);
}