package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PayloadsClientHost do Sunrise (espelho DUSH).
 * Side: client. Queue exact application bytes to the connected server, using the frozen declaration for its current protocol. Optional absent channels return UnsupportedPeer. Frame refusal and Backpress
 * Metodo: send_payload_to_server  |  assinatura: fn send_payload_to_server( &mut self, id: &PayloadId, bytes: PayloadBytes, ) -> Result<PayloadAccepted, PayloadSendError>;
 */
@SideAnnotation(Side.CLIENT)
public interface PayloadsClientHost extends Host {
    // send_payload_to_server fn send_payload_to_server( &mut self, id: &PayloadId, bytes: PayloadBytes, ) -> Result<PayloadAccepted, PayloadSendError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}