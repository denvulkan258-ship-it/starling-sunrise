package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerCooldownsBackend do Sunrise (espelho DUSH).
 * Side: server. Every group the player waits on and its ticks left, ordered by group.
 * Metodo: player_item_cooldowns  |  assinatura: fn player_item_cooldowns(&self, player: PlayerRef) -> Option<Vec<ItemCooldown>>;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerCooldownsBackend extends Host {
    // player_item_cooldowns fn player_item_cooldowns(&self, player: PlayerRef) -> Option<Vec<ItemCooldown>>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}