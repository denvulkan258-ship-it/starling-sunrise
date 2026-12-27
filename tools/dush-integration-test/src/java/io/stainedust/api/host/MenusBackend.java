package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MenusBackend do Sunrise (espelho DUSH).
 * Side: server. Container id (0 for the player's inventory menu).
 * Metodo: menu_container_id  |  assinatura: fn menu_container_id(&self, menu: MenuRef) -> Option<i32>;
 */
@SideAnnotation(Side.SERVER)
public interface MenusBackend extends Host {
    // menu_container_id fn menu_container_id(&self, menu: MenuRef) -> Option<i32>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}