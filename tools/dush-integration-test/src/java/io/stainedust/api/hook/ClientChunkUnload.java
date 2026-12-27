package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Chunk `chunk` (`[x, z]`, in chunks) of `dimension` is leaving this client's level (NeoForge's `ChunkEvent.Unload` on the client): once per column whose data is freed, with its blocks still there, just before they are freed. Told on every route that frees a column: the server's forget packet, a newer column taking the slot of one out of view, the view radius shrinking, and the client level going (a dimension change, a respawn into another level, leaving the server). The view centre moving away tells nothing: `ClientChunkCache` keeps those columns in their slots, out of view, and shows one again untold when it is back in view, with no `client_chunk_load`. That is wider than NeoForge, which tells only the forget packet, so a listener never keeps state for a column that is gone. Only on a client of a server, a LAN guest included; an integrated world's own chunks have the server's `chunk_unload`. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface ClientChunkUnload {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void clientChunkUnload(java.lang.String dimension, java.lang.Object chunk, CallbackInfo ci);
}