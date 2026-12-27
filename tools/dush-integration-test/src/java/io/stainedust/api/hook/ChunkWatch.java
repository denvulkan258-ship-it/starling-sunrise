package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `player` started watching `chunk` (NeoForge's `ChunkWatchEvent.Watch`): the chunk came into their view and goes to their client, once until `chunk_unwatch`. Vanilla tells it as the chunk is queued (`ChunkMap.markChunkPendingToSend`); Sunrise picks a chunk only as it sends it, so this comes just before `chunk_sent` for the same chunk. Told after the server's network step for the level, and a handler sees the state after that step; the order per player and chunk is vanilla's. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface ChunkWatch {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void chunkWatch(java.lang.Object player, java.lang.Object chunk, CallbackInfo ci);
}