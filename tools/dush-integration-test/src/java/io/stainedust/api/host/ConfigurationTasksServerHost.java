package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ConfigurationTasksServerHost do Sunrise (espelho DUSH).
 * Side: server. Whether the peer negotiated this configuration channel.
 * Metodo: configuration_has_channel  |  assinatura: fn configuration_has_channel( &self, connection: ConfigurationConnection, channel: &PayloadId, ) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface ConfigurationTasksServerHost extends Host {
    // configuration_has_channel fn configuration_has_channel( &self, connection: ConfigurationConnection, channel: &PayloadId, ) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}