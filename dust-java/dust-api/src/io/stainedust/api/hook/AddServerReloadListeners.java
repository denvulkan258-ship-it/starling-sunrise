package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register server data reload listeners after packs are selected. The [`ReloadContext`] gives registry access at registration, as `AddServerReloadListenersEvent.getRegistryAccess` does. Runs every data load on the owning server thread; world handles, services and transactions are not present on this context. Existing data-load callbacks retain their [`DataLoadContext`]. Each listener's `prepare` returns an owned action, consumed once on the server thread after all prepares succeed. Registration errors are returned and logged at the call, without stopping the reload. A panicking registration callback contributes no ordered or retained listeners or dependencies; unrelated callbacks still run.
 */
public final class AddServerReloadListeners {
    public static final String ID = "add_server_reload_listeners";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:AddServerReloadListenersEvent";

    private AddServerReloadListeners() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
