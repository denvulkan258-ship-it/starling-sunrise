package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Client-side evaluation of a mod's namespaced conditional item model property. Set value only for a property your mod owns; unhandled properties stay false. The owned stack snapshot is the one being resolved, including nested bundle items. `bundle_selected` is the runtime bundle selection index; -1 means none.
 */
@SideAnnotation(Side.CLIENT)
public interface ItemModelProperty {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void itemModelProperty(java.lang.String property, java.lang.Object stack, java.lang.Integer bundleselected, java.lang.Boolean value, CallbackInfo ci);
}