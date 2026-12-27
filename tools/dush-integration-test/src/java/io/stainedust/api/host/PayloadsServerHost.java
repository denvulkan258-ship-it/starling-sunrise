package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PayloadsServerHost do Sunrise (espelho DUSH).
 * Side: server. Queue the same application bytes on each of `players`' connections: one crossing and one buffer for the whole group, where `player_send_payload` repeats both per player. Each send follow
 * Metodo: players_send_payload  |  assinatura: fn players_send_payload( &mut self, players: &[PlayerRef], id: &PayloadId, bytes: PayloadBytes, ) -> u32;
 */
@SideAnnotation(Side.SERVER)
public interface PayloadsServerHost extends Host {
    // players_send_payload fn players_send_payload( &mut self, players: &[PlayerRef], id: &PayloadId, bytes: PayloadBytes, ) -> u32;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}