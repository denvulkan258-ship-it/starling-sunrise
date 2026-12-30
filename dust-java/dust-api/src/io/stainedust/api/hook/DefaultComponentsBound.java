package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Items' default components are bound and readable (NeoForge's `DefaultDataComponentsBoundEvent`); `cause` says how, as `tags_updated`'s does. The place to build or rebuild caches derived from item defaults (stack sizes, food, tool rules): from now on the default-component reads return the published defaults, `modify_default_components`' edits included. `ServerDataLoad`: on the server once its data tables are built, on a world's first open and after `/reload`. `ClientPacketReceived`: on a client once it applied the tags its server sent, at login and for each update in play. Each fires right before `tags_updated` with the same cause; `cause.should_update_static_data()` is false for an integrated server's client, so data the two threads share is updated once. Receives a [`ReloadContext`] for published data queries; world handles and transactions are not present on this context.
 */
public final class DefaultComponentsBound {
    public static final String ID = "default_components_bound";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private DefaultComponentsBound() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
