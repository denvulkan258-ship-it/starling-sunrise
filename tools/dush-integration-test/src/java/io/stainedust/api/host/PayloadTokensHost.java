package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host PayloadTokensHost do Sunrise (espelho DUSH).
 * Side: both. Whether `token` is one this load's registrar handed out: the frozen declaration at its slot has its id, protocol, direction and schema, and its owning mod is on. Anything else (forged, fro
 * Metodo: check_payload_token  |  assinatura: fn check_payload_token(&self, token: &PayloadToken) -> Result<(), PayloadSendError>;
 */
@SideAnnotation(Side.BOTH)
public interface PayloadTokensHost extends Host {
    // check_payload_token fn check_payload_token(&self, token: &PayloadToken) -> Result<(), PayloadSendError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}