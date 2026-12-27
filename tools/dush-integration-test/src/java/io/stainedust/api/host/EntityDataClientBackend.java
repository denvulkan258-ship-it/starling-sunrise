package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityDataClientBackend do Sunrise (espelho DUSH).
 * Side: client. Saves the client replica as `Entity.saveWithoutId` does, without the root `id`. This is not a copy of server NBT: it uses the replica's own state and defaults for data the server never s
 * Metodo: entity_client_nbt  |  assinatura: fn entity_client_nbt(&self, entity: EntityRef) -> Option<Compound>;
 */
@SideAnnotation(Side.CLIENT)
public interface EntityDataClientBackend extends Host {
    // entity_client_nbt fn entity_client_nbt(&self, entity: EntityRef) -> Option<Compound>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}