package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register codecs in the enchantment value and entity effect type registries. Selected definitions bind their named codec once during resource loading. The decoded effect runs at its component's stage, not as a global hit listener. A refusing or panicking registration callback publishes none of its codecs.
 */
@SideAnnotation(Side.SERVER)
public interface RegisterEnchantmentEffects {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerEnchantmentEffects(java.lang.Object effects, CallbackInfo ci);
}