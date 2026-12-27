package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before client disconnect teardown (`Minecraft.disconnect`, NeoForge's `ClientPlayerNetworkEvent.LoggingOut`). Fires once per actual client disconnect before the client level, handles, or session are torn down, including no-player disconnect transitions where both `player` and `game_mode` are `None`. Does not fire on a dimension change or reconfiguration. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientPlayerLoggingOut {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientPlayerLoggingOut(java.util.Optional<java.lang.Object> player, java.util.Optional<java.lang.Object> gamemode, CallbackInfo ci);
}