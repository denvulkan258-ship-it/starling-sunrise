package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ItemEntitiesBackend do Sunrise (espelho DUSH).
 * Side: server. Lend `ItemEntity.getItem` once, as in [`ItemEntityRef::with_stack`].
 * Metodo: item_entity_stack  |  assinatura: fn item_entity_stack( &self, item: ItemEntityRef, read: &mut dyn for<'a> FnMut(ItemStackView<'a>), ) -> Option<()>;
 */
@SideAnnotation(Side.SERVER)
public interface ItemEntitiesBackend extends Host {
    // item_entity_stack fn item_entity_stack( &self, item: ItemEntityRef, read: &mut dyn for<'a> FnMut(ItemStackView<'a>), ) -> Option<()>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}