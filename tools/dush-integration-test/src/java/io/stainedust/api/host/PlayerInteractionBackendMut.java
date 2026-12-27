package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerInteractionBackendMut do Sunrise (espelho DUSH).
 * Side: server. Sets `LivingEntity.attackStrengthTicker`, which a Java mod writes through an accessor: a mod that strikes several targets in one gesture sets the swing's value back before each [`player_
 * Metodo: player_set_attack_strength_ticker  |  assinatura: fn player_set_attack_strength_ticker(&mut self, player: PlayerRef, ticks: i32) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerInteractionBackendMut extends Host {
    // player_set_attack_strength_ticker fn player_set_attack_strength_ticker(&mut self, player: PlayerRef, ticks: i32) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}