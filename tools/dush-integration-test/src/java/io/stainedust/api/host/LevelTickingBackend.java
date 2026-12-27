package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelTickingBackend do Sunrise (espelho DUSH).
 * Side: server. Whether this is the level in place: the one the server ticks now, whose block entities the game's own capabilities read and write and whose capabilities `LevelRef::capability` looks up. 
 * Metodo: level_in_place  |  assinatura: fn level_in_place(&self, level: LevelRef) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface LevelTickingBackend extends Host {
    // level_in_place fn level_in_place(&self, level: LevelRef) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}