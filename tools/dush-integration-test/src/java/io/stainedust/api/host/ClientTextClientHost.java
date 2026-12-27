package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ClientTextClientHost do Sunrise (espelho DUSH).
 * Side: client. `Component.getVisualOrderText()`: current-language, styled characters in visual order, including bidi shaping and mirroring. Available outside drawing, including client setup. Sink indic
 * Metodo: visit_text_visual_order  |  assinatura: fn visit_text_visual_order( &self, text: &Text, visit: &mut dyn FnMut(VisualTextCharacterRef<'_>) -> bool, ) -> bool;
 */
@SideAnnotation(Side.CLIENT)
public interface ClientTextClientHost extends Host {
    // visit_text_visual_order fn visit_text_visual_order( &self, text: &Text, visit: &mut dyn FnMut(VisualTextCharacterRef<'_>) -> bool, ) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}