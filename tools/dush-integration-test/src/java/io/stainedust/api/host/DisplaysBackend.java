package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host DisplaysBackend do Sunrise (espelho DUSH).
 * Side: server. Which `Display` subclass the entity is.
 * Metodo: display_kind  |  assinatura: fn display_kind(&self, display: DisplayRef) -> Option<DisplayKind>;
 */
@SideAnnotation(Side.SERVER)
public interface DisplaysBackend extends Host {
    // display_kind fn display_kind(&self, display: DisplayRef) -> Option<DisplayKind>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}