package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host BlockEntityDrawContext do Sunrise (espelho DUSH).
 * `PoseStack.pushPose`: `pop` comes back to the pose as it is now.
 * Metodo: push  |  assinatura: fn push(&mut self);
 */
@SideAnnotation(Side.SERVER)
public interface BlockEntityDrawContext extends Host {
    // push fn push(&mut self);
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}