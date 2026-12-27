package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host Profiles do Sunrise (espelho DUSH).
 * Side: server. The profile of the account named `name`, any case (`ProfileResolver.fetchByName`): its UUID from the name lookup, then the session service's signed profile. A name `StringUtil.isValidPla
 * Metodo: resolve_name  |  assinatura: fn resolve_name(&self, name: &str) -> ProfileResolution;
 */
@SideAnnotation(Side.SERVER)
public interface Profiles extends Host {
    // resolve_name fn resolve_name(&self, name: &str) -> ProfileResolution;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}