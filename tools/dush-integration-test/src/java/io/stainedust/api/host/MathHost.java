package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MathHost do Sunrise (espelho DUSH).
 * Side: both. The native engine's fixed selection for the seven platform-dependent Java Math operations. This read allocates nothing on the native path. It identifies behavior, not the machine. See [`Ma
 * Metodo: math_profile  |  assinatura: fn math_profile(&self) -> MathProfile;
 */
@SideAnnotation(Side.BOTH)
public interface MathHost extends Host {
    // math_profile fn math_profile(&self) -> MathProfile;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}