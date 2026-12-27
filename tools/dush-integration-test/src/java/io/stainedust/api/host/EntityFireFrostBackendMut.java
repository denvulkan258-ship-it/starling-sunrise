package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityFireFrostBackendMut do Sunrise (espelho DUSH).
 * Side: server. Grants a player, mob or armor stand fire immunity or clears its grant. The last write wins; `false` cannot remove built-in immunity. Granting silently clears any current burn. The grant 
 * Metodo: entity_set_fire_immunity  |  assinatura: fn entity_set_fire_immunity(&mut self, entity: EntityRef, immune: bool) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface EntityFireFrostBackendMut extends Host {
    // entity_set_fire_immunity fn entity_set_fire_immunity(&mut self, entity: EntityRef, immune: bool) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}