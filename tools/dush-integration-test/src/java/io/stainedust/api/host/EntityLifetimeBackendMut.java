package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityLifetimeBackendMut do Sunrise (espelho DUSH).
 * Side: server. Removes the entity with no death and no loot (`Entity.discard`): a chest boat or a minecart with a chest still drops what it holds, and a boat its lead, as vanilla's `remove` does. False
 * Metodo: entity_discard  |  assinatura: fn entity_discard(&mut self, entity: EntityRef) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface EntityLifetimeBackendMut extends Host {
    // entity_discard fn entity_discard(&mut self, entity: EntityRef) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}