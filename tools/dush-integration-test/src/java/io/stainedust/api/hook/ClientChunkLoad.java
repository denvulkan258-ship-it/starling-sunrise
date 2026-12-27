package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Chunk `chunk` (`[x, z]`, in chunks) of `dimension` came into this client's level from the server (NeoForge's `ChunkEvent.Load` on the client, whose `isNewChunk` is always false there): once per chunk packet the client adopts, after the column and its block entities are in the level, so a listener reads its blocks through `ClientHost`. A column the server sends again while it is resident is told again. Only on a client of a server, a LAN guest included; an integrated world's own chunks have the server's `chunk_load`. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientChunkLoad {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientChunkLoad(java.lang.String dimension, java.lang.Object chunk, CallbackInfo ci);
}