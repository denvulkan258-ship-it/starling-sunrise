package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `dimension`'s level opened on the server (NeoForge's `LevelEvent.Load`, posted in `MinecraftServer.createLevels`): before any of its chunks (`chunk_load`), so a mod sets up what it keeps for the level here. At startup the Overworld fires first, before its initial world spawn is chosen; the remaining levels follow the configured `LEVEL_STEM` registry traversal. Do not assume any particular order among them. Each fires before the next level is available. Idle column eviction leaves the level open: it does not fire `level_unload`, and revisiting that level does not fire `level_load` again. Explicitly opened runtime levels can fire this while parked: `event.dimension` names the opened level, not the Host's current level. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface LevelLoad {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void levelLoad(java.lang.String dimension, CallbackInfo ci);
}