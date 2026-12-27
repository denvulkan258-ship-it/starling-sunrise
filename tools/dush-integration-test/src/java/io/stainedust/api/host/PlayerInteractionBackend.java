package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerInteractionBackend do Sunrise (espelho DUSH).
 * Side: both. `Player.getAttackStrengthScale(partial)`: the charge the player's next `Player.attack` reads, from 0 (just swung) to 1 (full), where `partial` (vanilla reads 0.5) is how far between ticks 
 * Metodo: player_attack_strength_scale  |  assinatura: fn player_attack_strength_scale(&self, player: PlayerRef, partial: f32) -> Option<f32>;
 */
@SideAnnotation(Side.BOTH)
public interface PlayerInteractionBackend extends Host {
    // player_attack_strength_scale fn player_attack_strength_scale(&self, player: PlayerRef, partial: f32) -> Option<f32>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}