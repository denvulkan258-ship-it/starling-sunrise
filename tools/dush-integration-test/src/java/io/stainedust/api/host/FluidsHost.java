package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host FluidsHost do Sunrise (espelho DUSH).
 * Side: both. Contents registered for `block`, or none if absent or no table has been built. Reads the current resource generation, including after reload.
 * Metodo: cauldron_content_for_block  |  assinatura: fn cauldron_content_for_block(&self, block: BlockKey) -> Option<CauldronContent>;
 */
@SideAnnotation(Side.BOTH)
public interface FluidsHost extends Host {
    // cauldron_content_for_block fn cauldron_content_for_block(&self, block: BlockKey) -> Option<CauldronContent>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}