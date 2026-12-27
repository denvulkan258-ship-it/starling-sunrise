package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host NetworkClientHost do Sunrise (espelho DUSH).
 * Side: client. Opens the chat screen with `text` typed in for the player to finish and send; nothing is sent. It can replace an open screen, including another chat screen or foreground prompt. A new ch
 * Metodo: open_chat  |  assinatura: fn open_chat(&mut self, text: &str) -> Result<(), String>;
 */
@SideAnnotation(Side.CLIENT)
public interface NetworkClientHost extends Host {
    // open_chat fn open_chat(&mut self, text: &str) -> Result<(), String>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}