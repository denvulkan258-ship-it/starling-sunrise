package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host BlockEntitiesHost do Sunrise (espelho DUSH).
 * Side: both. Find a block entity in a loaded chunk of an open level, or on a client in the level it shows. Tick and menu callbacks keep the entity resident and readable until removal.
 * Metodo: block_entity  |  assinatura: fn block_entity(&self, level: LevelRef, pos: [i32; 3]) -> Option<BlockEntityRef>;
 */
@SideAnnotation(Side.BOTH)
public interface BlockEntitiesHost extends Host {
    // block_entity fn block_entity(&self, level: LevelRef, pos: [i32; 3]) -> Option<BlockEntityRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}