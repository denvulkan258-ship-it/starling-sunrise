package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host Messages do Sunrise (espelho DUSH).
 * Side: server. A system line in every player's chat and the server's log. Refuses text deeper than 512 component nodes before applying any changes.
 * Metodo: broadcast  |  assinatura: fn broadcast(&self, line: Text) -> Result<(), TextFormError>;
 */
@SideAnnotation(Side.SERVER)
public interface Messages extends Host {
    // broadcast fn broadcast(&self, line: Text) -> Result<(), TextFormError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}