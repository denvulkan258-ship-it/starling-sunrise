package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host DataMapsBackend do Sunrise (espelho DUSH).
 * Side: both. Entry `entry` of registry `registry`: its published NBT value in data map `map`, before typed decoding. The tag borrows from this backend, not the lookup IDs. Clone it only to retain it be
 * Metodo: data_map_value  |  assinatura: fn data_map_value( &self, registry: &str, entry: &str, map: &str, ) -> Result<Option<&Tag>, DataMapError>;
 */
@SideAnnotation(Side.BOTH)
public interface DataMapsBackend extends Host {
    // data_map_value fn data_map_value( &self, registry: &str, entry: &str, map: &str, ) -> Result<Option<&Tag>, DataMapError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}