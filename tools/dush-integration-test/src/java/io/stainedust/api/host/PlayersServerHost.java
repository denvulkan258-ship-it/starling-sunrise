package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayersServerHost do Sunrise (espelho DUSH).
 * Side: server. Create or retrieve a connectionless player for the level currently in place.
 * Metodo: fake_player  |  assinatura: fn fake_player(&mut self, level: LevelRef, uuid: u128, name: &str) -> Option<PlayerRef>;
 */
@SideAnnotation(Side.SERVER)
public interface PlayersServerHost extends Host {
    // fake_player fn fake_player(&mut self, level: LevelRef, uuid: u128, name: &str) -> Option<PlayerRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}