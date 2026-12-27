package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelChunksBackendMut do Sunrise (espelho DUSH).
 * Side: server. Queues the loaded chunk of any open server level (active or parked) to go whole again with its light, block entities and biomes when that level broadcasts changes after the column's ligh
 * Metodo: chunk_resend  |  assinatura: fn chunk_resend(&mut self, chunk: ChunkRef) -> Result<(), ChunkRefusal>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelChunksBackendMut extends Host {
    // chunk_resend fn chunk_resend(&mut self, chunk: ChunkRef) -> Result<(), ChunkRefusal>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}