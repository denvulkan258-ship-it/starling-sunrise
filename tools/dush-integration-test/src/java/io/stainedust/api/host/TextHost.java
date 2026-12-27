package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host TextHost do Sunrise (espelho DUSH).
 * Side: both. `Component.getString()`: resolve translations, arguments, keybinds and siblings to plain characters. Styles do not add characters; literal legacy formatting codes remain. On the client and
 * Metodo: text_string  |  assinatura: fn text_string(&self, text: &Text) -> String;
 */
@SideAnnotation(Side.BOTH)
public interface TextHost extends Host {
    // text_string fn text_string(&self, text: &Text) -> String;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}