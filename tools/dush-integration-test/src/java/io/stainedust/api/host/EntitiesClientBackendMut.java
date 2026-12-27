package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntitiesClientBackendMut do Sunrise (espelho DUSH).
 * Side: client. Spawn sprint particles when called explicitly by a client mod. A valid entity returns true even if the block beneath it is invisible. Returns false for stale, untracked, server-side, or 
 * Metodo: entity_sprint_particles  |  assinatura: fn entity_sprint_particles(&mut self, entity: EntityRef) -> bool;
 */
@SideAnnotation(Side.CLIENT)
public interface EntitiesClientBackendMut extends Host {
    // entity_sprint_particles fn entity_sprint_particles(&mut self, entity: EntityRef) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}