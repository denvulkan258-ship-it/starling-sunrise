package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PlayersClientHost do Sunrise (espelho DUSH).
 * Side: client. For a client mod: sets the local player's fall-flying flag (`LivingEntity.startFallFlying`) from `player_tick_pre`, so the tick's own glide detection sends `START_FALL_FLYING` as a jump-
 * Metodo: start_local_player_gliding  |  assinatura: fn start_local_player_gliding(&mut self) -> bool;
 */
@SideAnnotation(Side.CLIENT)
public interface PlayersClientHost extends Host {
    // start_local_player_gliding fn start_local_player_gliding(&mut self) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}