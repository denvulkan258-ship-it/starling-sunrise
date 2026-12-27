package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host MenusClientHost do Sunrise (espelho DUSH).
 * Side: client. The local player in a logged-in client world.
 * Metodo: local_player  |  assinatura: fn local_player(&self) -> Option<PlayerRef>;
 */
@SideAnnotation(Side.CLIENT)
public interface MenusClientHost extends Host {
    // local_player fn local_player(&self) -> Option<PlayerRef>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}