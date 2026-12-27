package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelEntitiesBackend do Sunrise (espelho DUSH).
 * Side: server. The engine side of [`LevelRef::entity_by_uuid`], whose doc holds the contract.
 * Metodo: level_entity_by_uuid  |  assinatura: fn level_entity_by_uuid(&self, level: LevelRef, uuid: EntityUuid) -> Option<EntityRef>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelEntitiesBackend extends Host {
    // level_entity_by_uuid fn level_entity_by_uuid(&self, level: LevelRef, uuid: EntityUuid) -> Option<EntityRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}