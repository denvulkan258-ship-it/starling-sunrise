package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerFakesBackend do Sunrise (espelho DUSH).
 * Side: server. Whether a live player handle names a connectionless actor.
 * Metodo: player_is_fake  |  assinatura: fn player_is_fake(&self, player: PlayerRef) -> Option<bool>;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerFakesBackend extends Host {
    // player_is_fake fn player_is_fake(&self, player: PlayerRef) -> Option<bool>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}