package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayerSleepBackendMut do Sunrise (espelho DUSH).
 * Side: server. Whether that player counts for `players_sleeping_percentage`: an ignored player who isn't in bed is left out of the players the night needs asleep, as a spectator is (an away-from-keyboa
 * Metodo: player_set_sleep_ignored  |  assinatura: fn player_set_sleep_ignored(&mut self, player: PlayerRef, ignored: bool) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface PlayerSleepBackendMut extends Host {
    // player_set_sleep_ignored fn player_set_sleep_ignored(&mut self, player: PlayerRef, ignored: bool) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}