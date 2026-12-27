package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ClientViewClientHost do Sunrise (espelho DUSH).
 * Side: client. The HUD tick counter (`Hud.getGuiTicks`): advances once per unpaused client tick, including on the title screen, independently of server tick freeze. Wraps as a Java int.
 * Metodo: gui_ticks  |  assinatura: fn gui_ticks(&self) -> i32;
 */
@SideAnnotation(Side.CLIENT)
public interface ClientViewClientHost extends Host {
    // gui_ticks fn gui_ticks(&self) -> i32;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}