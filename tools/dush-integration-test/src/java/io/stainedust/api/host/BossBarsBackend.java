package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host BossBarsBackend do Sunrise (espelho DUSH).
 * Side: server. The bar's id (`CustomBossEvent.customId`), or None for a stale handle.
 * Metodo: boss_bar_id  |  assinatura: fn boss_bar_id(&self, bar: BossBarRef) -> Option<String>;
 */
@SideAnnotation(Side.SERVER)
public interface BossBarsBackend extends Host {
    // boss_bar_id fn boss_bar_id(&self, bar: BossBarRef) -> Option<String>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}