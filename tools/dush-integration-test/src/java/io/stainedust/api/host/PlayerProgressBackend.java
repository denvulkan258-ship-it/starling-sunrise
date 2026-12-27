package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerProgressBackend do Sunrise (espelho DUSH).
 * Side: server. The value of statistic `stat_type` for `key` (`minecraft:stone`, `minecraft:jump`...), as `ServerStatsCounter.getValue`: 0 when never counted. Reads the player's own counter even during 
 * Metodo: player_stat  |  assinatura: fn player_stat(&self, player: PlayerRef, stat_type: StatType, key: &str) -> Option<i32>;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerProgressBackend extends Host {
    // player_stat fn player_stat(&self, player: PlayerRef, stat_type: StatType, key: &str) -> Option<i32>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}