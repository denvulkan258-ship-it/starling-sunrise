package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerSessionBackend do Sunrise (espelho DUSH).
 * Side: server. The IP address the player connects from, without the port. Displaced connected players keep their address; an acting player with no known connection has an empty address. None for a stal
 * Metodo: player_address  |  assinatura: fn player_address(&self, player: PlayerRef) -> Option<&str>;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerSessionBackend extends Host {
    // player_address fn player_address(&self, player: PlayerRef) -> Option<&str>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}