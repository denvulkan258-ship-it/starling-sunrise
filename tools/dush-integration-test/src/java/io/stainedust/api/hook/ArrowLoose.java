package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `ArrowLooseEvent`: an armed bow is released or a player fires a loaded crossbow. Cancel or set `charge` negative to prevent the shot; a crossbow starts at `1` and other non-negative values do not change its shot. A bow uses the edited held-tick charge. `has_ammo` is always true.
 */
@SideAnnotation(Side.SERVER)
public interface ArrowLoose {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void arrowLoose(java.lang.Object stack, java.lang.Boolean hasammo, java.lang.Integer charge, java.lang.Boolean canceled, CallbackInfo ci);
}