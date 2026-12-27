package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host BlockEntitiesBackend do Sunrise (espelho DUSH).
 * Side: both. The block entity's type (`BlockEntity.getType`).
 * Metodo: block_entity_kind  |  assinatura: fn block_entity_kind(&self, entity: BlockEntityRef) -> Option<BlockEntityTypeKey>;
 */
@SideAnnotation(Side.BOTH)
public interface BlockEntitiesBackend extends Host {
    // block_entity_kind fn block_entity_kind(&self, entity: BlockEntityRef) -> Option<BlockEntityTypeKey>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}