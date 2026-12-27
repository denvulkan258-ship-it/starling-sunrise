package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host CameraDrawContext do Sunrise (espelho DUSH).
 * A quad of corners `corners` in solid `argb`. False, with nothing drawn, for a coordinate that is not finite.
 * Metodo: quad  |  assinatura: fn quad(&mut self, corners: [[f32; 3]; 4], argb: u32) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface CameraDrawContext extends Host {
    // quad fn quad(&mut self, corners: [[f32; 3]; 4], argb: u32) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}