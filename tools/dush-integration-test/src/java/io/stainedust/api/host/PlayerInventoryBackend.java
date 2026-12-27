package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerInventoryBackend do Sunrise (espelho DUSH).
 * Side: both. `Inventory.getSelectedSlot`: the hotbar slot the player holds, 0..9. On a client, [`crate::ClientHost::select_hotbar_slot`] chooses it.
 * Metodo: player_selected_slot  |  assinatura: fn player_selected_slot(&self, player: PlayerRef) -> Option<usize>;
 */
@SideAnnotation(Side.BOTH)
public interface PlayerInventoryBackend extends Host {
    // player_selected_slot fn player_selected_slot(&self, player: PlayerRef) -> Option<usize>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}