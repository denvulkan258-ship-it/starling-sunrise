package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register server data reload listeners after packs are selected. The [`ReloadContext`] gives registry access at registration, as `AddServerReloadListenersEvent.getRegistryAccess` does. Runs every data load on the owning server thread; world handles, services and transactions are not present on this context. Existing data-load callbacks retain their [`DataLoadContext`]. Each listener's `prepare` returns an owned action, consumed once on the server thread after all prepares succeed. Registration errors are returned and logged at the call, without stopping the reload. A panicking registration callback contributes no ordered or retained listeners or dependencies; unrelated callbacks still run.
 */
@SideAnnotation(Side.SERVER)
public interface AddServerReloadListeners {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void addServerReloadListeners(java.lang.Object listeners, CallbackInfo ci);
}