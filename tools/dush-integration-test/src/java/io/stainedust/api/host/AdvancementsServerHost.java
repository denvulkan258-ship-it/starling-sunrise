package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host AdvancementsServerHost do Sunrise (espelho DUSH).
 * Side: server. `ServerAdvancementManager.get(id)`: the loaded advancement `id`, from the set the last data-pack load or `/reload` built (loaded on first use). None when no advancement has that id.
 * Metodo: advancement  |  assinatura: fn advancement(&mut self, id: &Identifier) -> Option<AdvancementInfo>;
 */
@SideAnnotation(Side.SERVER)
public interface AdvancementsServerHost extends Host {
    // advancement fn advancement(&mut self, id: &Identifier) -> Option<AdvancementInfo>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}