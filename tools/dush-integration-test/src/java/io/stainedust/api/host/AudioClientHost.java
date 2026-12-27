package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host AudioClientHost do Sunrise (espelho DUSH).
 * Side: client. Gives the mixer a native source of interleaved signed 16-bit PCM, like NeoForge's `SoundInstance.getStream`. The mixer takes ownership and calls [`AudioStream::read`] serially on the out
 * Metodo: open_audio_stream  |  assinatura: fn open_audio_stream( &self, _spec: &StreamSpec, _source: Box<dyn AudioStream>, ) -> Result<AudioStreamRef, AudioRefusal>;
 */
@SideAnnotation(Side.CLIENT)
public interface AudioClientHost extends Host {
    // open_audio_stream fn open_audio_stream( &self, _spec: &StreamSpec, _source: Box<dyn AudioStream>, ) -> Result<AudioStreamRef, AudioRefusal>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}