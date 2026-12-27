package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host Players do Sunrise (espelho DUSH).
 * Side: server. The real players on this server, in join order, including an integrated server's own player even when the world is not open to LAN. Empty on a client.
 * Metodo: server_players  |  assinatura: fn server_players(&self) -> Vec<PlayerRef>;
 */
@SideAnnotation(Side.SERVER)
public interface Players extends Host {
    // server_players fn server_players(&self) -> Vec<PlayerRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}