package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The client is dropping its level for `dimension` (`LevelEvent.Unload` from `Minecraft.setLevel`, `clearClientLevel`, and `disconnect`). On replacement, the new level's load is heard first, but `host.level(event.dimension)` still resolves the retiring level, and previously acquired handles can still read its chunks and available synchronized datapack registries in this callback. Reconfiguration, leaving a server, and quitting all unload the current level once. When quitting single player, this fires before halting its server. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientLevelUnload {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientLevelUnload(java.lang.String dimension, CallbackInfo ci);
}