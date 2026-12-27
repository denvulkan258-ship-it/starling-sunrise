package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelBlocksBackend do Sunrise (espelho DUSH).
 * Visit one resident block's read-only level and resolved capability inputs, or do nothing when the position cannot be resolved. The borrow ends before server defaults.
 * Metodo: level_with_capability_site  |  assinatura: fn level_with_capability_site( &self, at: BlockSide, visit: &mut dyn FnMut(&dyn LevelHost, BlockCapabilitySite), ) -> Result<(), LevelReadError>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelBlocksBackend extends Host {
    // level_with_capability_site fn level_with_capability_site( &self, at: BlockSide, visit: &mut dyn FnMut(&dyn LevelHost, BlockCapabilitySite), ) -> Result<(), LevelReadError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}