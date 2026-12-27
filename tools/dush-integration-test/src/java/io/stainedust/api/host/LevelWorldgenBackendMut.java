package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelWorldgenBackendMut do Sunrise (espelho DUSH).
 * Side: server. Place the feature `feature` (a `minecraft:worldgen/feature` id, `minecraft:oak` or `mymod:ender_tree`) at `pos`, as `/place feature` does (`Feature.place` with the level's random and chu
 * Metodo: level_place_feature  |  assinatura: fn level_place_feature( &mut self, level: LevelRef, feature: &str, pos: [i32; 3], ) -> Result<bool, PlaceFeatureRefusal>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelWorldgenBackendMut extends Host {
    // level_place_feature fn level_place_feature( &mut self, level: LevelRef, feature: &str, pos: [i32; 3], ) -> Result<bool, PlaceFeatureRefusal>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}