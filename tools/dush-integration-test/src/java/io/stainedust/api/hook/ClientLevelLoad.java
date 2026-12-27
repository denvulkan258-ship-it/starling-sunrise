package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The client made a new level for `dimension` (NeoForge's `LevelEvent.Load` from the `ClientLevel` constructor): on joining a server, single player's own included, and on changing dimension. `host.level(event.dimension)` resolves the new level before it is installed. The new level can read datapack registries already synchronized by the server; its chunks arrive later. On replacement, `client_level_unload` follows while the retiring level and its own handles still resolve. Client-side, on the window; the server's levels have `level_load`.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientLevelLoad {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientLevelLoad(java.lang.String dimension, CallbackInfo ci);
}