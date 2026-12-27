package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerMenusBackend do Sunrise (espelho DUSH).
 * Side: both. A player's current supported menu, or the inventory menu when none is open. On a client, only the local player's menu is available: its slots and carried stack are the client's view (serve
 * Metodo: player_container_menu  |  assinatura: fn player_container_menu(&self, player: PlayerRef) -> Option<MenuRef>;
 */
@SideAnnotation(Side.BOTH)
public interface PlayerMenusBackend extends Host {
    // player_container_menu fn player_container_menu(&self, player: PlayerRef) -> Option<MenuRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}