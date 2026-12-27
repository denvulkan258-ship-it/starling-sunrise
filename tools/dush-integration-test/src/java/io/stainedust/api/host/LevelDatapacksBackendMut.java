package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelDatapacksBackendMut do Sunrise (espelho DUSH).
 * Side: server. One roll of the loot table `table` (`mymod:sifting/gravel`, the world's data packs merged), handed back instead of dropped: `LootTable.getRandomItems(LootParams)` with `origin` as ORIGIN
 * Metodo: level_roll_loot  |  assinatura: fn level_roll_loot( &mut self, level: LevelRef, table: &str, origin: [f64; 3], tool: Option<&ItemStack>, entity: Option<EntityRef>, ) -> Result<Option<Vec<ItemStack>>, StackWriteError>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelDatapacksBackendMut extends Host {
    // level_roll_loot fn level_roll_loot( &mut self, level: LevelRef, table: &str, origin: [f64; 3], tool: Option<&ItemStack>, entity: Option<EntityRef>, ) -> Result<Option<Vec<ItemStack>>, StackWriteError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}