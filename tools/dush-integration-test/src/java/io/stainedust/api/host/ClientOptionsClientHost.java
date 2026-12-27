package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ClientOptionsClientHost do Sunrise (espelho DUSH).
 * Side: client. A snapshot of the current input preferences.
 * Metodo: input_options  |  assinatura: fn input_options(&self) -> ClientInputOptions;
 */
@SideAnnotation(Side.CLIENT)
public interface ClientOptionsClientHost extends Host {
    // input_options fn input_options(&self) -> ClientInputOptions;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}