package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerFoodBackend do Sunrise (espelho DUSH).
 * Side: both. `FoodData.needsFood`: the food level is below 20.
 * Metodo: player_needs_food  |  assinatura: fn player_needs_food(&self, player: PlayerRef) -> Option<bool>;
 */
@SideAnnotation(Side.BOTH)
public interface PlayerFoodBackend extends Host {
    // player_needs_food fn player_needs_food(&self, player: PlayerRef) -> Option<bool>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}