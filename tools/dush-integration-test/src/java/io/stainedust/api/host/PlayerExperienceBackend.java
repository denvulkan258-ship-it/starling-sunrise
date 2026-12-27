package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerExperienceBackend do Sunrise (espelho DUSH).
 * Side: server. `Player.takeXpDelay`: the ticks before the player can take the next experience orb.
 * Metodo: player_exp_cooldown  |  assinatura: fn player_exp_cooldown(&self, player: PlayerRef) -> Option<u32>;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerExperienceBackend extends Host {
    // player_exp_cooldown fn player_exp_cooldown(&self, player: PlayerRef) -> Option<u32>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}