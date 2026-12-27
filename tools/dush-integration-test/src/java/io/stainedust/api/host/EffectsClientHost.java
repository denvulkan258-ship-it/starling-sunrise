package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EffectsClientHost do Sunrise (espelho DUSH).
 * Muffles the game's sounds for a while, as ears ringing after a close blast hear them: `amount` (0 to 1) of every sound's volume is taken away and `lowpass` (0 to 1) dulls it, from untouched to a 300 H
 * Metodo: muffle_sounds  |  assinatura: fn muffle_sounds(&mut self, amount: f32, lowpass: f32, ticks: u32, exempt: &[&str]) -> bool;
 */
@SideAnnotation(Side.SERVER)
public interface EffectsClientHost extends Host {
    // muffle_sounds fn muffle_sounds(&mut self, amount: f32, lowpass: f32, ticks: u32, exempt: &[&str]) -> bool;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}