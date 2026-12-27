package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host BossBarsBackendMut do Sunrise (espelho DUSH).
 * Side: server. `ServerBossEvent.setName`: viewers are sent the new name. Refuses text deeper than 512 component nodes before applying any changes.
 * Metodo: boss_bar_set_name  |  assinatura: fn boss_bar_set_name(&mut self, bar: BossBarRef, name: Text) -> Result<bool, TextFormError>;
 */
@SideAnnotation(Side.SERVER)
public interface BossBarsBackendMut extends Host {
    // boss_bar_set_name fn boss_bar_set_name(&mut self, bar: BossBarRef, name: Text) -> Result<bool, TextFormError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}