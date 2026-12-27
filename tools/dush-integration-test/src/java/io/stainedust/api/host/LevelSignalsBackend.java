package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelSignalsBackend do Sunrise (espelho DUSH).
 * Side: server. `BlockState.isRedstoneConductor(level, pos)` of the block at `pos`: whether it passes redstone power through it (a full block that conducts: stone yes; glass, slabs and pistons' heads no
 * Metodo: level_is_redstone_conductor  |  assinatura: fn level_is_redstone_conductor(&self, level: LevelRef, pos: [i32; 3]) -> Option<bool>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelSignalsBackend extends Host {
    // level_is_redstone_conductor fn level_is_redstone_conductor(&self, level: LevelRef, pos: [i32; 3]) -> Option<bool>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}