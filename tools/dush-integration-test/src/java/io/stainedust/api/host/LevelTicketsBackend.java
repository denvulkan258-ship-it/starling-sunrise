package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelTicketsBackend do Sunrise (espelho DUSH).
 * Side: server. Whether any watered-area ticket covers this block (`FarmlandWaterManager.hasBlockWaterTicket`). Minimum bounds are inclusive and maximum bounds exclusive on all three axes. Reads active 
 * Metodo: level_has_water_ticket  |  assinatura: fn level_has_water_ticket(&self, level: LevelRef, pos: [i32; 3]) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface LevelTicketsBackend extends Host {
    // level_has_water_ticket fn level_has_water_ticket(&self, level: LevelRef, pos: [i32; 3]) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}