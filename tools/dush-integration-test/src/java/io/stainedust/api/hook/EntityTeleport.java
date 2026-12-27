package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server entity was moved by a same-level teleport command, after its position changed. `entity` is its network id; `from` and `to` are coordinates in `dimension`. This hook reports command teleports that use Sunrise's same-level target path; it does not change vanilla's movement.
 */
@SideAnnotation(Side.SERVER)
public interface EntityTeleport {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void entityTeleport(java.lang.String dimension, java.lang.Integer entity, java.lang.Object from, java.lang.Object to, CallbackInfo ci);
}