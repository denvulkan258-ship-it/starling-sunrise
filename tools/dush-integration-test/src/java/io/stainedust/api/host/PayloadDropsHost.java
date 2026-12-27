package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PayloadDropsHost do Sunrise (espelho DUSH).
 * Side: both. The drops of `Droppable` channel `id` so far, by cause, over every connection of this game (a server's clientbound drops, a client's serverbound ones, and the server's refusals of a client
 * Metodo: payload_drop_counts  |  assinatura: fn payload_drop_counts( &self, id: &PayloadId, ) -> Result<Option<PayloadDropCounts>, LevelReadError>;
 */
@SideAnnotation(Side.BOTH)
public interface PayloadDropsHost extends Host {
    // payload_drop_counts fn payload_drop_counts( &self, id: &PayloadId, ) -> Result<Option<PayloadDropCounts>, LevelReadError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}