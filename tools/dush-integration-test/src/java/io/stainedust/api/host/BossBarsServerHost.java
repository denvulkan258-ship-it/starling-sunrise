package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host BossBarsServerHost do Sunrise (espelho DUSH).
 * Side: server. An existing custom boss bar by id (`minecraft:` when no namespace), or None. Saved bars are there from the world's start, as vanilla's `CustomBossEvents`. Boss bars of mobs and raids are
 * Metodo: boss_bar  |  assinatura: fn boss_bar(&self, id: &str) -> Option<BossBarRef>;
 */
@SideAnnotation(Side.SERVER)
public interface BossBarsServerHost extends Host {
    // boss_bar fn boss_bar(&self, id: &str) -> Option<BossBarRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}