package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelCollisionBackend do Sunrise (espelho DUSH).
 * Side: both. Visit the block's empty-context collision shape (`BlockState.getCollisionShape`, `VoxelShape.forAllBoxes`). Each box is block-local `[min_x, min_y, min_z, max_x, max_y, max_z]`. Returning 
 * Metodo: level_visit_block_collision  |  assinatura: fn level_visit_block_collision( &self, level: LevelRef, pos: [i32; 3], visit: &mut dyn FnMut([f64; 6]) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;
 */
@SideAnnotation(Side.BOTH)
public interface LevelCollisionBackend extends Host {
    // level_visit_block_collision fn level_visit_block_collision( &self, level: LevelRef, pos: [i32; 3], visit: &mut dyn FnMut([f64; 6]) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, LevelReadError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}