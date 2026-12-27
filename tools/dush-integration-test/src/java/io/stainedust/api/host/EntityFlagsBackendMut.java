package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityFlagsBackendMut do Sunrise (espelho DUSH).
 * Side: server. Silences the entity or lets it make sounds again (`Entity.setSilent`), for every kind of entity. Saved as `Silent`. False for a stale handle.
 * Metodo: entity_set_silent  |  assinatura: fn entity_set_silent(&mut self, entity: EntityRef, silent: bool) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface EntityFlagsBackendMut extends Host {
    // entity_set_silent fn entity_set_silent(&mut self, entity: EntityRef, silent: bool) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}