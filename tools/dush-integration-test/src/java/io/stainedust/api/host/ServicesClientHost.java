package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ServicesClientHost do Sunrise (espelho DUSH).
 * The calling mod's handle for submitting work to the client thread from any thread. Obtain it in `client_setup` and clone it into workers that cannot borrow a host. Returns `None` when the client loop 
 * Metodo: client_executor  |  assinatura: fn client_executor(&self) -> Option<ClientExecutor>;
 */
@SideAnnotation(Side.SERVER)
public interface ServicesClientHost extends Host {
    // client_executor fn client_executor(&self) -> Option<ClientExecutor>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}