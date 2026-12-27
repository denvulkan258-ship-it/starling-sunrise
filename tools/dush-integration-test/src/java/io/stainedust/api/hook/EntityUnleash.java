package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A leashed mob's leash was removed, before any lead drop is handled (Bukkit's `EntityUnleashEvent`).
 */
@SideAnnotation(Side.SERVER)
public interface EntityUnleash {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entityUnleash(java.lang.Integer entity, java.lang.String kind, CallbackInfo ci);
}