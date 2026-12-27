package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host DisplaysServerHost do Sunrise (espelho DUSH).
 * Side: server. Narrows an entity to a display, or None for another kind, a stale handle or a client.
 * Metodo: display  |  assinatura: fn display(&self, entity: EntityRef) -> Option<DisplayRef>;
 */
@SideAnnotation(Side.SERVER)
public interface DisplaysServerHost extends Host {
    // display fn display(&self, entity: EntityRef) -> Option<DisplayRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}