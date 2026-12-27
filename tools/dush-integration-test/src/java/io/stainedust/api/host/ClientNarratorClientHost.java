package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ClientNarratorClientHost do Sunrise (espelho DUSH).
 * Side: client. Has the narrator say `text` as a system message, through the same `GameNarrator` the game's own narration uses: `Narration::Now` is `saySystemNow` (cuts off what is being said), `Narrati
 * Metodo: narrate  |  assinatura: fn narrate(&mut self, text: &Text, when: Narration) -> Result<(), NarrateError>;
 */
@SideAnnotation(Side.CLIENT)
public interface ClientNarratorClientHost extends Host {
    // narrate fn narrate(&mut self, text: &Text, when: Narration) -> Result<(), NarrateError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}