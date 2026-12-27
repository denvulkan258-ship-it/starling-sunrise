package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ScreensClientHost do Sunrise (espelho DUSH).
 * Submit a notification to the window's toast manager. The next toast update offers it to `toast_add` as `ToastKind::Mod` before inserting or replacing anything. An accepted matching kind restarts the d
 * Metodo: add_toast  |  assinatura: fn add_toast(&self, toast: ModToast) -> Result<(), AddToastError>;
 */
@SideAnnotation(Side.SERVER)
public interface ScreensClientHost extends Host {
    // add_toast fn add_toast(&self, toast: ModToast) -> Result<(), AddToastError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}