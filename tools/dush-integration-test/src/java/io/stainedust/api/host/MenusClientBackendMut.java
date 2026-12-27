package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MenusClientBackendMut do Sunrise (espelho DUSH).
 * Side: client. Submit clicks on the local player's live menu through normal prediction and `ContainerClick`. Slots use the same menu order as `slot`; `None` is outside (-999). All clicks are validated 
 * Metodo: menu_click  |  assinatura: fn menu_click(&mut self, menu: MenuRef, clicks: &[MenuClick]) -> bool;
 */
@SideAnnotation(Side.CLIENT)
public interface MenusClientBackendMut extends Host {
    // menu_click fn menu_click(&mut self, menu: MenuRef, clicks: &[MenuClick]) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}