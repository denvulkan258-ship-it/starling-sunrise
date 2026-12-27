package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A boat or minecart is about to be destroyed at `pos`. TNT minecarts that prime instead of breaking are not heard. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface VehicleDestroy {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void vehicleDestroy(java.lang.String kind, java.lang.Object pos, CallbackInfo ci);
}