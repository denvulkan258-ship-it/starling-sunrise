package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterColorResolvers {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerColorResolvers(java.lang.Object resolvers, CallbackInfo ci);
}