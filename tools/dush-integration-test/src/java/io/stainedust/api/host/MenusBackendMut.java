package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MenusBackendMut do Sunrise (espelho DUSH).
 * Side: server. How many of `stack` the live menu slot holds (`Slot.mayPlace`, then `Slot.getMaxStackSize`), probing the live [`ResourceHandler`] (`is_valid`, then `capacity_int` as in NeoForge's `Resou
 * Metodo: menu_probe_slot_holds  |  assinatura: fn menu_probe_slot_holds( &mut self, menu: MenuRef, slot: usize, stack: &ItemStack, ) -> Result<Option<u32>, LevelReadError>;
 */
@SideAnnotation(Side.SERVER)
public interface MenusBackendMut extends Host {
    // menu_probe_slot_holds fn menu_probe_slot_holds( &mut self, menu: MenuRef, slot: usize, stack: &ItemStack, ) -> Result<Option<u32>, LevelReadError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}