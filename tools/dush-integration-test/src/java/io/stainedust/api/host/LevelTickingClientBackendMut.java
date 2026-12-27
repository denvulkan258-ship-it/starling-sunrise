package io.stainedust.api.host;

import io.stainedust.api.Side;
import io.stainedust.api.Host;
import io.stainedust.api.SideAnnotation;
/**
 * Host LevelTickingClientBackendMut do Sunrise (espelho DUSH).
 * Side: client. Lend the client level's live stream (`ClientLevel.random`) to `draw`. Run no callback when the handle is stale or the client has no loaded level. See [`LevelRef::with_random`].
 * Metodo: with_level_random  |  assinatura: fn with_level_random(&mut self, level: LevelRef, draw: RandomDraw<'_>);
 */
@SideAnnotation(Side.CLIENT)
public interface LevelTickingClientBackendMut extends Host {
    // with_level_random fn with_level_random(&mut self, level: LevelRef, draw: RandomDraw<'_>);
    // Metodos do host preenchidos pelo gerador a partir dos mappings.
}