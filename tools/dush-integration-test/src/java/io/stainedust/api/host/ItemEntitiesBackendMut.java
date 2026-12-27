package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ItemEntitiesBackendMut do Sunrise (espelho DUSH).
 * Side: server. Writes a stack using `ItemEntity.setItem`. Passing `None` or an air stack stores an empty stack, which normal `ItemEntity.tick` discards on its next tick (use the removal handle to disca
 * Metodo: item_entity_set_stack  |  assinatura: fn item_entity_set_stack( &mut self, item: ItemEntityRef, stack: Option<ItemStack>, ) -> Result<bool, StackWriteError>;
 */
@SideAnnotation(Side.SERVER)
public interface ItemEntitiesBackendMut extends Host {
    // item_entity_set_stack fn item_entity_set_stack( &mut self, item: ItemEntityRef, stack: Option<ItemStack>, ) -> Result<bool, StackWriteError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}