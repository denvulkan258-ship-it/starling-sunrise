package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host DrawContext do Sunrise (espelho DUSH).
 * The GUI's size in GUI pixels, width then height.
 * Metodo: size  |  assinatura: fn size(&self) -> [f32; 2] { unimplemented!("DrawContext::size") } /// Item `item`'s icon drawn with model `model` (`minecraft:paper` as /// `mymod:wheel_icon`, an `item_model` of a content mod's), as [`Self::item`] /// draws one; false for an unknown item. fn item_model(&mut self, item: ItemKey, model: &str, at: [f32; 2], size: f32) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface DrawContext extends Host {
    // size fn size(&self) -> [f32; 2] { unimplemented!("DrawContext::size") } /// Item `item`'s icon drawn with model `model` (`minecraft:paper` as /// `mymod:wheel_icon`, an `item_model` of a content mod's), as [`Self::item`] /// draws one; false for an unknown item. fn item_model(&mut self, item: ItemKey, model: &str, at: [f32; 2], size: f32) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}