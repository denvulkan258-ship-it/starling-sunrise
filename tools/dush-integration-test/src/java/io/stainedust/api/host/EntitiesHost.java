package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntitiesHost do Sunrise (espelho DUSH).
 * Side: both. The entity `id` (the id events carry) as a handle for the `entity_*` methods: None with no world open, or for no such entity in the accessible sections of the level in place or among the s
 * Metodo: entity  |  assinatura: fn entity(&self, id: u32) -> Option<EntityRef>;
 */
@SideAnnotation(Side.BOTH)
public interface EntitiesHost extends Host {
    // entity fn entity(&self, id: u32) -> Option<EntityRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}