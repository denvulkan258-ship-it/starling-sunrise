package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A boat or minecart was created at `pos`, after it joined the level. `kind` is the vehicle type. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface VehicleCreate {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void vehicleCreate(java.lang.String kind, java.lang.Object pos, CallbackInfo ci);
}