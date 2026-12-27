package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Items' default components are bound and readable (NeoForge's `DefaultDataComponentsBoundEvent`); `cause` says how, as `tags_updated`'s does. The place to build or rebuild caches derived from item defaults (stack sizes, food, tool rules): from now on the default-component reads return the published defaults, `modify_default_components`' edits included. `ServerDataLoad`: on the server once its data tables are built, on a world's first open and after `/reload`. `ClientPacketReceived`: on a client once it applied the tags its server sent, at login and for each update in play. Each fires right before `tags_updated` with the same cause; `cause.should_update_static_data()` is false for an integrated server's client, so data the two threads share is updated once. Receives a [`ReloadContext`] for published data queries; world handles and transactions are not present on this context.
 */
@SideAnnotation(Side.BOTH)
public interface DefaultComponentsBound {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void defaultComponentsBound(java.lang.Object cause, CallbackInfo ci);
}