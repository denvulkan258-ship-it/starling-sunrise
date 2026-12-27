package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelBlockUpdatesBackend do Sunrise (espelho DUSH).
 * Side: server. The capability generation at `pos`: a number that changes when a provider says its answer there changed ([`LevelRef::invalidate_capabilities`]) and when the chunk of a position a provide
 * Metodo: level_capability_generation  |  assinatura: fn level_capability_generation(&self, level: LevelRef, pos: [i32; 3]) -> Option<u64>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelBlockUpdatesBackend extends Host {
    // level_capability_generation fn level_capability_generation(&self, level: LevelRef, pos: [i32; 3]) -> Option<u64>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}