package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerCooldownsBackendMut do Sunrise (espelho DUSH).
 * Side: server. `ItemCooldowns.addCooldown(group, ticks)`: starts (or restarts) the group's cooldown, and the player's client draws it on every item of the group (`ServerItemCooldowns.onCooldownStarted`
 * Metodo: player_set_item_cooldown  |  assinatura: fn player_set_item_cooldown(&mut self, player: PlayerRef, group: &str, ticks: i32) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerCooldownsBackendMut extends Host {
    // player_set_item_cooldown fn player_set_item_cooldown(&mut self, player: PlayerRef, group: &str, ticks: i32) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}