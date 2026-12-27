package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntityPhysicsBackend do Sunrise (espelho DUSH).
 * Side: both. The entity's velocity in blocks a tick (`Entity.getDeltaMovement`). A player's is the move its client last reported (`getKnownMovement`); an entity Sunrise doesn't simulate (a display, a p
 * Metodo: entity_delta_movement  |  assinatura: fn entity_delta_movement(&self, entity: EntityRef) -> Option<[f64; 3]>; /// Side: server. /// The server's accumulated `Entity.fallDistance`, in blocks. For a player this is /// the distance tracked from accepted moves. Zero for a kind that does not keep a fall /// distance; None when the handle is stale or its body is unavailable. fn entity_fall_distance(&self, entity: EntityRef) -> Option<f64>;
 */
@SideAnnotation(Side.BOTH)
public interface EntityPhysicsBackend extends Host {
    // entity_delta_movement fn entity_delta_movement(&self, entity: EntityRef) -> Option<[f64; 3]>; /// Side: server. /// The server's accumulated `Entity.fallDistance`, in blocks. For a player this is /// the distance tracked from accepted moves. Zero for a kind that does not keep a fall /// distance; None when the handle is stale or its body is unavailable. fn entity_fall_distance(&self, entity: EntityRef) -> Option<f64>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}