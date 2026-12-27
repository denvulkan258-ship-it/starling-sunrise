package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityIdentityBackend do Sunrise (espelho DUSH).
 * Side: both. The entity's name as plain text (`Entity.getName`): its custom name, a player's name, else its type's name. On a client (API @API:client_entity_refs@), from the custom name the server sync
 * Metodo: entity_name  |  assinatura: fn entity_name(&self, entity: EntityRef) -> Option<String>;
 */
@SideAnnotation(Side.BOTH)
public interface EntityIdentityBackend extends Host {
    // entity_name fn entity_name(&self, entity: EntityRef) -> Option<String>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}