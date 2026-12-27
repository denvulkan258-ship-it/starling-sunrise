package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `player` stopped watching `chunk` (NeoForge's `ChunkWatchEvent.UnWatch`, `ChunkMap.dropChunk`): it left their view, or they leave the level (through a portal or a teleport, or respawning) or the server. Once for each chunk `chunk_watch` told of. After a disconnect the player handle no longer reads. Told after the server's network step for the level, with the state after that step, as `chunk_watch`. Not told when the server stops. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface ChunkUnwatch {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void chunkUnwatch(java.lang.Object player, java.lang.Object chunk, CallbackInfo ci);
}