package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Chunk `chunk` of `dimension` left the world (NeoForge's `ChunkEvent.Unload`), including eviction of idle columns while the level remains open. Don't read its blocks. Its block entities are still there, but changes made in this hook aren't saved: as in vanilla, the chunk is saved before it unloads. Not told when the world closes, which `level_unload` and `server_stopping`/`server_stopped` tell. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface ChunkUnload {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void chunkUnload(java.lang.String dimension, java.lang.Object chunk, CallbackInfo ci);
}