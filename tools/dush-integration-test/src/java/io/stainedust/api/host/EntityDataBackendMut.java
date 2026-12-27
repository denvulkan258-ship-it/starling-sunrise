package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityDataBackendMut do Sunrise (espelho DUSH).
 * Side: server. The entity's data as `/data get entity` shows it (`Entity.saveWithoutId`): its compound without `id`. An entity with no UUID yet gets the one it will be saved with. API 386.
 * Metodo: entity_nbt  |  assinatura: fn entity_nbt(&mut self, entity: EntityRef) -> Option<Compound>;
 */
@SideAnnotation(Side.SERVER)
public interface EntityDataBackendMut extends Host {
    // entity_nbt fn entity_nbt(&mut self, entity: EntityRef) -> Option<Compound>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}