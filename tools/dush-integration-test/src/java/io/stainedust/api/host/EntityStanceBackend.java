package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityStanceBackend do Sunrise (espelho DUSH).
 * Side: both. `Entity.isSpectator`: true for a player in spectator mode, false for every other entity. On a client, a player's game mode as its `PlayerInfo` says (`AbstractClientPlayer.gameMode`), the l
 * Metodo: entity_spectator  |  assinatura: fn entity_spectator(&self, entity: EntityRef) -> Option<bool>;
 */
@SideAnnotation(Side.BOTH)
public interface EntityStanceBackend extends Host {
    // entity_spectator fn entity_spectator(&self, entity: EntityRef) -> Option<bool>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}