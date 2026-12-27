package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityDataBackend do Sunrise (espelho DUSH).
 * Side: server. Borrow the entity's scoreboard tag set (`Entity.entityTags()`). An entity without tags has an [`empty view`](EntityTags::is_empty). A stale handle or unavailable context returns `None`. 
 * Metodo: entity_tags  |  assinatura: fn entity_tags(&self, entity: EntityRef) -> Option<EntityTags<'_>>;
 */
@SideAnnotation(Side.SERVER)
public interface EntityDataBackend extends Host {
    // entity_tags fn entity_tags(&self, entity: EntityRef) -> Option<EntityTags<'_>>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}