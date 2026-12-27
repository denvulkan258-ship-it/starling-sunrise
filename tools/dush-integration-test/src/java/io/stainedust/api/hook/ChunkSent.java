package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `chunk`'s packet went to `player` (NeoForge's `ChunkWatchEvent.Sent`, at the end of `PlayerChunkSender.sendChunk`), after `chunk_watch`, so a mod can send its own data for the chunk now. Told after the server's network step for the level, with the state after that step, as `chunk_watch`. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface ChunkSent {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void chunkSent(java.lang.Object player, java.lang.Object chunk, CallbackInfo ci);
}