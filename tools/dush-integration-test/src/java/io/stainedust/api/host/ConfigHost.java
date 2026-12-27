package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ConfigHost do Sunrise (espelho DUSH).
 * Physical process, not the logical side of this hook.
 * Metodo: dist  |  assinatura: fn dist(&self) -> Dist;
 */
@SideAnnotation(Side.SERVER)
public interface ConfigHost extends Host {
    // dist fn dist(&self) -> Dist;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}