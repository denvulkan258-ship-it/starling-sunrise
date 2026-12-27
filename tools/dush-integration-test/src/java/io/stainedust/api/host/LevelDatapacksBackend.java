package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelDatapacksBackend do Sunrise (espelho DUSH).
 * Side: both. Visit borrowed entry IDs (`addon:fire`) of a datapack registry in lexical order. The published set stays pinned for the whole visit; no registry lock is held during `visit`. Copy an ID ins
 * Metodo: level_visit_datapack_entries  |  assinatura: fn level_visit_datapack_entries( &self, level: LevelRef, registry: &str, visit: &mut dyn FnMut(&str) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, DatapackReadError>;
 */
@SideAnnotation(Side.BOTH)
public interface LevelDatapacksBackend extends Host {
    // level_visit_datapack_entries fn level_visit_datapack_entries( &self, level: LevelRef, registry: &str, visit: &mut dyn FnMut(&str) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, DatapackReadError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}