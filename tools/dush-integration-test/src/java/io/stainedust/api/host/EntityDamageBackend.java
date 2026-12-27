package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityDamageBackend do Sunrise (espelho DUSH).
 * Side: server. `Entity.isPermanentlyInvulnerable`: the `Invulnerable` flag, which only damage that bypasses invulnerability (the void, `/kill`) or a creative player gets past. Every kind of entity keep
 * Metodo: entity_permanently_invulnerable  |  assinatura: fn entity_permanently_invulnerable(&self, entity: EntityRef) -> Option<bool>;
 */
@SideAnnotation(Side.SERVER)
public interface EntityDamageBackend extends Host {
    // entity_permanently_invulnerable fn entity_permanently_invulnerable(&self, entity: EntityRef) -> Option<bool>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}