package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ResourcesHost do Sunrise (espelho DUSH).
 * Side: both. Open the original file from the winning pack, as `ResourceManager.getResource` and `Resource.open` do, not the bytes merged for a renderer or reload listener. In priority order, each pack 
 * Metodo: open_resource  |  assinatura: fn open_resource( &self, pack_type: PackType, identifier: &Identifier, ) -> Result<Option<Box<dyn std::io::Read + '_>>, ResourceOpenError>;
 */
@SideAnnotation(Side.BOTH)
public interface ResourcesHost extends Host {
    // open_resource fn open_resource( &self, pack_type: PackType, identifier: &Identifier, ) -> Result<Option<Box<dyn std::io::Read + '_>>, ResourceOpenError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}