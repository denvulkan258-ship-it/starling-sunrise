package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelTicketsBackendMut do Sunrise (espelho DUSH).
 * Side: server. Mark the half-open box `min <= pos < max` as watered (`FarmlandWaterManager.addAABBTicket`). For 5x1x5 farmland starting at [0, 64, 0], use min [0, 64, 0], max [5, 65, 5]. Farmland check
 * Metodo: level_add_water_ticket  |  assinatura: fn level_add_water_ticket( &mut self, level: LevelRef, min: [i32; 3], max: [i32; 3], ) -> Option<WaterTicket>;
 */
@SideAnnotation(Side.SERVER)
public interface LevelTicketsBackendMut extends Host {
    // level_add_water_ticket fn level_add_water_ticket( &mut self, level: LevelRef, min: [i32; 3], max: [i32; 3], ) -> Option<WaterTicket>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}