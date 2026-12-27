package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ClientInputClientBackendMut do Sunrise (espelho DUSH).
 * Side: client. Holds any resolved vanilla mapping down or lets it go (`KeyMapping.setDown`), without adding a click. For a hold-style mapping this replaces its logical state until the next input for th
 * Metodo: vanilla_key_mapping_set_down  |  assinatura: fn vanilla_key_mapping_set_down( &mut self, mapping: VanillaKeyMappingRef, down: bool, ) -> Result<(), MappingError>;
 */
@SideAnnotation(Side.CLIENT)
public interface ClientInputClientBackendMut extends Host {
    // vanilla_key_mapping_set_down fn vanilla_key_mapping_set_down( &mut self, mapping: VanillaKeyMappingRef, down: bool, ) -> Result<(), MappingError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}