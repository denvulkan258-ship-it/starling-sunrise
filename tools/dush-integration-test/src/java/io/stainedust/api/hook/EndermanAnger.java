package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `player` stares at `enderman` (NeoForge's `EndermanAngerEvent`, at the end of `Enderman.isBeingStaredBy`): the look is within the enderman's cone, in line of sight, and no carved pumpkin hides the face. Asked each time the enderman's goals check the stare: to get angry, to freeze while looked at and to teleport away up close. Set `cancel` and that stare doesn't count. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface EndermanAnger {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void endermanAnger(java.lang.Object enderman, java.lang.Object player, java.lang.Boolean cancel, CallbackInfo ci);
}