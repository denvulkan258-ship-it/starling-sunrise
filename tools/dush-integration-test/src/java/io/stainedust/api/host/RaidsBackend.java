package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host RaidsBackend do Sunrise (espelho DUSH).
 * Side: server. `Raid.getCenter`.
 * Metodo: raid_center  |  assinatura: fn raid_center(&self, raid: RaidRef) -> Option<[i32; 3]>; /// Side: server. /// `Raid.getRaidOmenLevel`: 0 to 5 in play, any value a mod set. fn raid_omen_level(&self, raid: RaidRef) -> Option<i32>;
 */
@SideAnnotation(Side.SERVER)
public interface RaidsBackend extends Host {
    // raid_center fn raid_center(&self, raid: RaidRef) -> Option<[i32; 3]>; /// Side: server. /// `Raid.getRaidOmenLevel`: 0 to 5 in play, any value a mod set. fn raid_omen_level(&self, raid: RaidRef) -> Option<i32>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}