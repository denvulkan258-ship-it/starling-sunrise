package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host BlockEntitiesBackendMut do Sunrise (espelho DUSH).
 * Side: server. `ServerLevel.sendBlockUpdated`: send the holder's block and update tag (including one-shot client update fields) on its level's next block broadcast. Requests before that broadcast coale
 * Metodo: block_entity_sync  |  assinatura: fn block_entity_sync(&mut self, entity: BlockEntityRef) -> Result<(), LevelWriteError>;
 */
@SideAnnotation(Side.SERVER)
public interface BlockEntitiesBackendMut extends Host {
    // block_entity_sync fn block_entity_sync(&mut self, entity: BlockEntityRef) -> Result<(), LevelWriteError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}