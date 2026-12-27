package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerModesBackend do Sunrise (espelho DUSH).
 * Side: server. `Player.hasInfiniteMaterials`: the `instabuild` ability, which creative mode gives.
 * Metodo: player_has_infinite_materials  |  assinatura: fn player_has_infinite_materials(&self, player: PlayerRef) -> Option<bool>;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerModesBackend extends Host {
    // player_has_infinite_materials fn player_has_infinite_materials(&self, player: PlayerRef) -> Option<bool>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}