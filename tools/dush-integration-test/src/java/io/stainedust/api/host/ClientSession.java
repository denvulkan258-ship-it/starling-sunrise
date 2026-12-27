package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ClientSession do Sunrise (espelho DUSH).
 * Side: client. The connected server's borrowed text, not a stale reconnect target. None outside a logged-in client world. External display names are not retained; memory connections have no address. Fr
 * Metodo: client_server  |  assinatura: fn client_server(&self) -> Option<ClientServer<'_>>;
 */
@SideAnnotation(Side.CLIENT)
public interface ClientSession extends Host {
    // client_server fn client_server(&self) -> Option<ClientServer<'_>>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}