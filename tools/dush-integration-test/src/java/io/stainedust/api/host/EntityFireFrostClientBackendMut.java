package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityFireFrostClientBackendMut do Sunrise (espelho DUSH).
 * Side: client. Sets or clears the same additive grant on this client's own copy of a player (including its local player), mob or armor stand. It affects local prediction and drawing only, preserving re
 * Metodo: entity_set_client_fire_immunity  |  assinatura: fn entity_set_client_fire_immunity(&mut self, entity: EntityRef, immune: bool) -> bool;
 */
@SideAnnotation(Side.CLIENT)
public interface EntityFireFrostClientBackendMut extends Host {
    // entity_set_client_fire_immunity fn entity_set_client_fire_immunity(&mut self, entity: EntityRef, immune: bool) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}