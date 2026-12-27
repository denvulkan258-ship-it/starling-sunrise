package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerInventoryBackendMut do Sunrise (espelho DUSH).
 * Side: server. `Inventory.setSelectedSlot`: makes `slot` (0 to 8) the hotbar slot the player holds and tells their client (`ClientboundSetHeldSlot`), as `/clear`-style server code does. A new slot ends
 * Metodo: player_set_selected_slot  |  assinatura: fn player_set_selected_slot(&mut self, player: PlayerRef, slot: usize) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerInventoryBackendMut extends Host {
    // player_set_selected_slot fn player_set_selected_slot(&mut self, player: PlayerRef, slot: usize) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}