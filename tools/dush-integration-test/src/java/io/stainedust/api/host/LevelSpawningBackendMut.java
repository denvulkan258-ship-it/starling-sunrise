package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelSpawningBackendMut do Sunrise (espelho DUSH).
 * Side: server. Spawns a mob of `kind` (`minecraft:zombie`) at `pos` in the level as `EntityType.spawn` does with `reason`: the entity type creates it (its Parts and attachments with it, and `entity_con
 * Metodo: level_spawn_mob  |  assinatura: fn level_spawn_mob( &mut self, level: LevelRef, kind: &str, pos: [f64; 3], reason: SpawnReason, ) -> Option<EntityRef>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelSpawningBackendMut extends Host {
    // level_spawn_mob fn level_spawn_mob( &mut self, level: LevelRef, kind: &str, pos: [f64; 3], reason: SpawnReason, ) -> Option<EntityRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}