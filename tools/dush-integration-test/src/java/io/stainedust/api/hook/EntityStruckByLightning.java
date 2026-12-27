package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A lightning bolt is about to hit `entity` (NeoForge's `EntityStruckByLightningEvent`, before `Entity.thunderHit`): once per bolt strike for each entity whose box meets the strike box (3 blocks around, 9 up), players included. `bolt` is the lightning bolt. Set `cancel` to spare the entity: no fire or damage, and no conversion (pig, villager, mooshroom, creeper, copper golem). It still counts as struck for Channeling's advancement. Not asked for a visual-only bolt, which hits nothing. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface EntityStruckByLightning {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void entityStruckByLightning(java.lang.Object entity, java.lang.Object bolt, java.lang.Boolean cancel, CallbackInfo ci);
}