package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerSleepBackend do Sunrise (espelho DUSH).
 * Side: server. Whether `player_set_sleep_ignored` left the player out of the night's sleep count. False for a player never ignored. None for a stale handle or a player who isn't online.
 * Metodo: player_sleep_ignored  |  assinatura: fn player_sleep_ignored(&self, player: PlayerRef) -> Option<bool>;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerSleepBackend extends Host {
    // player_sleep_ignored fn player_sleep_ignored(&self, player: PlayerRef) -> Option<bool>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}