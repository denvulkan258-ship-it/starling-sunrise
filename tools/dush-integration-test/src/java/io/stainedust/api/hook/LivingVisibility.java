package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * How visible `entity` is to `looking` (NeoForge's `LivingVisibilityEvent`, last in `LivingEntity.getVisibilityPercent`): the range a mob's targeting check sees it from is scaled by `visibility`. It comes in as vanilla's percent (sneaking 0.8, invisibility by armour cover, a worn head's `mob_visibility`: 0.5 to its own mob type); multiply it to scale. Values below 0 count as 0, and the result is clamped to 10. Asked for any living target, by the mobs whose targeting checks scale by visibility (hostile targeting, sensors, the happy ghast's tempt). A mob target comes in without the sneaking factor, which vanilla reads through `isDiscrete`. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface LivingVisibility {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void livingVisibility(java.lang.Object entity, java.util.Optional<java.lang.Object> looking, java.lang.Double visibility, CallbackInfo ci);
}