package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ClientInputClientHost do Sunrise (espelho DUSH).
 * Side: client. Where the mouse is, in GUI pixels.
 * Metodo: cursor  |  assinatura: fn cursor(&self) -> [f32; 2]; /// Side: client. /// Resolve `owner`'s registered mapping `id` once after registration, usually in `client_setup`. /// Keep the handle for subsequent calls; save the owner and id, not the handle. Any mod can /// resolve, read, rebind or reset any registered mapping. /// Returns [`ModKeyRefusal::NotRegistered`] for an unknown owner or id and /// [`ModKeyRefusal::Unavailable`] when there is no client backend in this host. fn mod_key_mapping(&self, owner: &str, id: &str) -> Result<ModKeyMappingRef, ModKeyRefusal>;
 */
@SideAnnotation(Side.CLIENT)
public interface ClientInputClientHost extends Host {
    // cursor fn cursor(&self) -> [f32; 2]; /// Side: client. /// Resolve `owner`'s registered mapping `id` once after registration, usually in `client_setup`. /// Keep the handle for subsequent calls; save the owner and id, not the handle. Any mod can /// resolve, read, rebind or reset any registered mapping. /// Returns [`ModKeyRefusal::NotRegistered`] for an unknown owner or id and /// [`ModKeyRefusal::Unavailable`] when there is no client backend in this host. fn mod_key_mapping(&self, owner: &str, id: &str) -> Result<ModKeyMappingRef, ModKeyRefusal>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}