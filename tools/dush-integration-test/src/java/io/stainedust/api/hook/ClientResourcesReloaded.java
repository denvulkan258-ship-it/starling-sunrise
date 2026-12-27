package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Render-thread notification after a resource-pack reload has applied successfully. Atlas, models, renderer and client caches already refer to the new resources. Selection/F3+T and server-pack reloads share this point; initial startup does not (`client_setup` is the once-only moment after the initial load). Receives a [`ClientReloadHost`] for published asset/data queries; world handles and transactions are not present on this context.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientResourcesReloaded {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientResourcesReloaded(CallbackInfo ci);
}