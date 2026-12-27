package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ClientInputClientBackend do Sunrise (espelho DUSH).
 * Side: client. The current binding name (`key.keyboard.w`, `key.mouse.left`, or `key.keyboard.unknown` when unbound), borrowed for the life of the host borrow. Reads through a foreign client return [`M
 * Metodo: vanilla_key_mapping_binding  |  assinatura: fn vanilla_key_mapping_binding( &self, mapping: VanillaKeyMappingRef, ) -> Result<&str, MappingError>;
 */
@SideAnnotation(Side.CLIENT)
public interface ClientInputClientBackend extends Host {
    // vanilla_key_mapping_binding fn vanilla_key_mapping_binding( &self, mapping: VanillaKeyMappingRef, ) -> Result<&str, MappingError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}