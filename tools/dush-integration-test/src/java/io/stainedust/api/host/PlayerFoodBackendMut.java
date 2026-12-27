package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerFoodBackendMut do Sunrise (espelho DUSH).
 * Side: server. `FoodData.eat(nutrition, saturationModifier)`: adds `nutrition` to the food level (0 to 20) and `nutrition * modifier * 2` to the saturation, which stays at most the food level.
 * Metodo: player_feed  |  assinatura: fn player_feed(&mut self, player: PlayerRef, nutrition: i32, saturation_modifier: f32) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerFoodBackendMut extends Host {
    // player_feed fn player_feed(&mut self, player: PlayerRef, nutrition: i32, saturation_modifier: f32) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}