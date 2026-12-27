package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EffectsClientBackend do Sunrise (espelho DUSH).
 * Side: client. Where a sound `play_local_sound` started is: waiting to start, playing, or over.
 * Metodo: sound_state  |  assinatura: fn sound_state(&self, sound: SoundRef) -> Option<SoundState>;
 */
@SideAnnotation(Side.CLIENT)
public interface EffectsClientBackend extends Host {
    // sound_state fn sound_state(&self, sound: SoundRef) -> Option<SoundState>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}