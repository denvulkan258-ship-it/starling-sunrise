package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A dropped item entity was successfully added to the server level.
 */
@SideAnnotation(Side.SERVER)
public interface ItemSpawn {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void itemSpawn(java.lang.Integer entity, java.lang.String item, java.lang.Integer count, java.lang.Object pos, CallbackInfo ci);
}