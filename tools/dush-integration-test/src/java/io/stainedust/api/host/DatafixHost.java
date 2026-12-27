package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host DatafixHost do Sunrise (espelho DUSH).
 * Side: both. Run the game's data fixers on one saved compound, from `data_version` to the current game data version. This needs no world, adds no `DataVersion` field, and runs no fixes that operate on 
 * Metodo: upgrade_nbt  |  assinatura: fn upgrade_nbt( &self, _kind: NbtDataType, _data_version: i32, _nbt: Compound, ) -> Result<Compound, NbtUpgradeError>;
 */
@SideAnnotation(Side.BOTH)
public interface DatafixHost extends Host {
    // upgrade_nbt fn upgrade_nbt( &self, _kind: NbtDataType, _data_version: i32, _nbt: Compound, ) -> Result<Compound, NbtUpgradeError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}