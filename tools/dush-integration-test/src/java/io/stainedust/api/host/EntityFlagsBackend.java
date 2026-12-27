package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityFlagsBackend do Sunrise (espelho DUSH).
 * Side: server. Whether the entity makes no sounds (`Entity.isSilent`, its `Silent` tag), for every kind of entity.
 * Metodo: entity_is_silent  |  assinatura: fn entity_is_silent(&self, entity: EntityRef) -> Option<bool>;
 */
@SideAnnotation(Side.SERVER)
public interface EntityFlagsBackend extends Host {
    // entity_is_silent fn entity_is_silent(&self, entity: EntityRef) -> Option<bool>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}