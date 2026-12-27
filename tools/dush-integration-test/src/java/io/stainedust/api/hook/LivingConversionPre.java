package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A mob is about to convert into another type (NeoForge's `LivingConversionEvent.Pre`, vanilla's `Mob.convertTo`): a zombie drowning, a piglin or hoglin in the Overworld, a tadpole growing, a mooshroom sheared by a dispenser, a pig or villager struck by lightning. `outcome` is the new type. Set `cancel` to keep the mob as it is; a drowning zombie starts its timers again. Not told: a mooshroom a player shears, a zombie villager's cure, a villager turned by a zombie.
 */
@SideAnnotation(Side.SERVER)
public interface LivingConversionPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void livingConversionPre(java.lang.Integer entity, java.lang.String kind, java.lang.String outcome, java.lang.Boolean cancel, CallbackInfo ci);
}