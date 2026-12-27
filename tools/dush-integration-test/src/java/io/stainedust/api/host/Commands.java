package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host Commands do Sunrise (espelho DUSH).
 * Side: server. A mod changed the commands it registers (`register_commands`): at the start of the next server tick every mod is asked again, the server dispatcher and its executors are replaced, and ev
 * Metodo: refresh_commands  |  assinatura: fn refresh_commands(&mut self);
 */
@SideAnnotation(Side.SERVER)
public interface Commands extends Host {
    // refresh_commands fn refresh_commands(&mut self);
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}