package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `LivingUseTotemEvent` at `LivingEntity.checkTotemDeathProtection`. Fires for each eligible hand's actual `death_protection` stack in main-hand, then off-hand order, until a candidate is accepted. Cancel to leave that stack alone and try the next hand. Damage that bypasses invulnerability never checks either hand. Accepted protection resolves before damage Post.
 */
@SideAnnotation(Side.SERVER)
public interface LivingUseTotem {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void livingUseTotem(java.lang.Integer entity, java.lang.String kind, java.lang.Object source, java.lang.Object hand, java.lang.Object stack, java.lang.Boolean cancel, CallbackInfo ci);
}