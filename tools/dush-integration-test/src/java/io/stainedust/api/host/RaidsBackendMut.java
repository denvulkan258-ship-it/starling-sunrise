package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host RaidsBackendMut do Sunrise (espelho DUSH).
 * Side: server. `Raid.setRaidOmenLevel`: any value, as vanilla assigns it (only `absorbRaidOmen` clamps, to 0 to 5). The raid is saved with it.
 * Metodo: raid_set_omen_level  |  assinatura: fn raid_set_omen_level(&mut self, raid: RaidRef, level: i32) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface RaidsBackendMut extends Host {
    // raid_set_omen_level fn raid_set_omen_level(&mut self, raid: RaidRef, level: i32) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}