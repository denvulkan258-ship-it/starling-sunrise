package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host RuntimeLevels do Sunrise (espelho DUSH).
 * Side: server. Open the level `id` (`mymod:instance/ab`), as `level` describes. The request is checked now and applied after this server tick's levels have ticked, never inside a level's tick: the leve
 * Metodo: open  |  assinatura: fn open(&mut self, id: &str, level: RuntimeLevel) -> Result<LevelRef, RuntimeLevelError>;
 */
@SideAnnotation(Side.SERVER)
public interface RuntimeLevels extends Host {
    // open fn open(&mut self, id: &str, level: RuntimeLevel) -> Result<LevelRef, RuntimeLevelError>;
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}