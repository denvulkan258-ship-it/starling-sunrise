package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerExperienceBackendMut do Sunrise (espelho DUSH).
 * Side: server. Sets `Player.takeXpDelay`: no orb is taken for `ticks` ticks. The change is not reported to `player_exp_cooldown_change`.
 * Metodo: player_set_exp_cooldown  |  assinatura: fn player_set_exp_cooldown(&mut self, player: PlayerRef, ticks: u32) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerExperienceBackendMut extends Host {
    // player_set_exp_cooldown fn player_set_exp_cooldown(&mut self, player: PlayerRef, ticks: u32) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}