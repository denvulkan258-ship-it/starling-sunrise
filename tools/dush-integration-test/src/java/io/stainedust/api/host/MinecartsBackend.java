package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MinecartsBackend do Sunrise (espelho DUSH).
 * Side: server. A furnace minecart's push (`MinecartFurnace.push`): the way its fuel drives it on rails, x and z; its y part stays between ticks and sets the push's length. None for another kind of cart
 * Metodo: minecart_push  |  assinatura: fn minecart_push(&self, cart: MinecartRef) -> Option<[f64; 3]>; /// Side: server. /// Which `AbstractMinecart` subclass the cart is. fn minecart_kind(&self, cart: MinecartRef) -> Option<MinecartKind>;
 */
@SideAnnotation(Side.SERVER)
public interface MinecartsBackend extends Host {
    // minecart_push fn minecart_push(&self, cart: MinecartRef) -> Option<[f64; 3]>; /// Side: server. /// Which `AbstractMinecart` subclass the cart is. fn minecart_kind(&self, cart: MinecartRef) -> Option<MinecartKind>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}