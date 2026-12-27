package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host ConfigServerHost do Sunrise (espelho DUSH).
 * Persist and publish a setting on this server and synchronously notify its owner. Returns `Ok(true)` if the value changed (`Range` values compare by bits), or `Ok(false)` if it was already equal.
 * Metodo: set_setting  |  assinatura: fn set_setting( &mut self, key: SettingKey, value: SettingValue, ) -> Result<bool, SettingAccessError>;
 */
@SideAnnotation(Side.SERVER)
public interface ConfigServerHost extends Host {
    // set_setting fn set_setting( &mut self, key: SettingKey, value: SettingValue, ) -> Result<bool, SettingAccessError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}