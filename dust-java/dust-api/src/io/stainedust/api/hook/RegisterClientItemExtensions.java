package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register worn equipment providers on the client, like NeoForge's RegisterClientExtensionsEvent. Each client resource load bakes the requested models and binds the requested atlas sprites before reload listeners apply. Models may use any valid namespace. Draw callbacks borrow the live stack and asset layer and select from those bindings. An ordinary registration error rejects only that call and preserves other successful registrations. A panic discards only that listener's batch. Do not keep references from a discarded batch. Server-only packages cannot listen.
 */
public final class RegisterClientItemExtensions {
    public static final String ID = "register_client_item_extensions";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterClientItemExtensionsEvent";

    private RegisterClientItemExtensions() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
