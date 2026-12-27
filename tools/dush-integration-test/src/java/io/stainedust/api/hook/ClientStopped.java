package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The client has finished shutting down, after `client_stopping`. Fires once on the render thread for an orderly client exit, not for a dedicated server. NeoForge's `ClientStoppedEvent`.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientStopped {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientStopped(CallbackInfo ci);
}