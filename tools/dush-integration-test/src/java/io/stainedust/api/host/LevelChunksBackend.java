package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelChunksBackend do Sunrise (espelho DUSH).
 * Side: server. A handle for chunk `pos` of an open level, loaded or not, so a mod can force an unloaded chunk. None for a stale handle, on a client, and for a chunk outside the world (`ChunkPos` past 3
 * Metodo: level_chunk_ref  |  assinatura: fn level_chunk_ref(&self, level: LevelRef, pos: [i32; 2]) -> Option<ChunkRef>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelChunksBackend extends Host {
    // level_chunk_ref fn level_chunk_ref(&self, level: LevelRef, pos: [i32; 2]) -> Option<ChunkRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}