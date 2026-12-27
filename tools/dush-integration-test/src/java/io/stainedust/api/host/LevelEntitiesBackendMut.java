package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelEntitiesBackendMut do Sunrise (espelho DUSH).
 * Side: server. Drops `stack` as a broken block drops it (`Block.popResource`): an item entity at a random point within a quarter block of the middle of `pos` (three draws from the level random, made fo
 * Metodo: level_pop_resource  |  assinatura: fn level_pop_resource( &mut self, level: LevelRef, pos: [i32; 3], stack: ItemStack, ) -> Result<Option<EntityRef>, StackWriteError>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelEntitiesBackendMut extends Host {
    // level_pop_resource fn level_pop_resource( &mut self, level: LevelRef, pos: [i32; 3], stack: ItemStack, ) -> Result<Option<EntityRef>, StackWriteError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}