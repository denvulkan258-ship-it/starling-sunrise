package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityIdentityBackendMut do Sunrise (espelho DUSH).
 * Side: server. Names the entity (`Entity.setCustomName`), or takes its name away with `None`: its name, its saved `CustomName` and, for a mob, an armor stand or a general row, what the players tracking
 * Metodo: entity_set_custom_name  |  assinatura: fn entity_set_custom_name( &mut self, entity: EntityRef, name: Option<Text>, ) -> Result<bool, TextFormError>;
 */
@SideAnnotation(Side.SERVER)
public interface EntityIdentityBackendMut extends Host {
    // entity_set_custom_name fn entity_set_custom_name( &mut self, entity: EntityRef, name: Option<Text>, ) -> Result<bool, TextFormError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}