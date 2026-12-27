package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MinecartsBackendMut do Sunrise (espelho DUSH).
 * Side: server. Sets a furnace minecart's push, as a player's click with fuel sets it toward them (`MinecartFurnace.interact`): a cart a mod drives runs that way while it has fuel. False for another kin
 * Metodo: minecart_set_push  |  assinatura: fn minecart_set_push(&mut self, cart: MinecartRef, push: [f64; 3]) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface MinecartsBackendMut extends Host {
    // minecart_set_push fn minecart_set_push(&mut self, cart: MinecartRef, push: [f64; 3]) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}