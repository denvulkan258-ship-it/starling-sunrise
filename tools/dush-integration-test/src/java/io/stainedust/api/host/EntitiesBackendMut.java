package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host EntitiesBackendMut do Sunrise (espelho DUSH).
 * Side: server. Writes the orb's signed points value (`ExperienceOrb.DATA_VALUE`, full `i32`). Saving truncates `Value` to `(short)` as vanilla `ExperienceOrb.addAdditionalSaveData` does. In `experience
 * Metodo: experience_orb_set_value  |  assinatura: fn experience_orb_set_value( &mut self, orb: ExperienceOrbRef, value: i32, ) -> Result<(), ExperienceOrbWriteError>;
 */
@SideAnnotation(Side.SERVER)
public interface EntitiesBackendMut extends Host {
    // experience_orb_set_value fn experience_orb_set_value( &mut self, orb: ExperienceOrbRef, value: i32, ) -> Result<(), ExperienceOrbWriteError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}