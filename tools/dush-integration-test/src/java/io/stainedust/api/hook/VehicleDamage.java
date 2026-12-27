package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A vehicle is about to take damage from a player's attack. `kind` is `boat` or the minecart type; mods may change `damage` or set `cancel` to leave its damage and wobble unchanged. The attack itself still completes. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface VehicleDamage {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void vehicleDamage(java.lang.String kind, java.lang.Float damage, java.lang.Boolean cancel, CallbackInfo ci);
}