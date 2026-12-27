package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PayloadsBackendMut do Sunrise (espelho DUSH).
 * Side: server. Queue exact application bytes for this live player's connection. The channel must be declared locally and negotiated for the current phase and direction. Publication waits for root commi
 * Metodo: player_send_payload  |  assinatura: fn player_send_payload( &mut self, player: PlayerRef, id: &PayloadId, bytes: PayloadBytes, ) -> Result<PayloadAccepted, PayloadSendError>;
 */
@SideAnnotation(Side.SERVER)
public interface PayloadsBackendMut extends Host {
    // player_send_payload fn player_send_payload( &mut self, player: PlayerRef, id: &PayloadId, bytes: PayloadBytes, ) -> Result<PayloadAccepted, PayloadSendError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}