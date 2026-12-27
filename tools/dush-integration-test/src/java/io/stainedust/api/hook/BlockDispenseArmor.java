package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A dispenser equipped `item` on the first eligible `target` in front of its block at `pos`. `target` is `player`, `mob` or `armor_stand`. The equip, item consumption, sound and game event have completed. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface BlockDispenseArmor {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void blockDispenseArmor(java.lang.String dimension, java.lang.Object pos, java.lang.String item, java.lang.String target, CallbackInfo ci);
}