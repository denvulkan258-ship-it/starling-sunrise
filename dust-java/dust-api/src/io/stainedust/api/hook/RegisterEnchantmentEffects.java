package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register codecs in the enchantment value and entity effect type registries. Selected definitions bind their named codec once during resource loading. The decoded effect runs at its component's stage, not as a global hit listener. A refusing or panicking registration callback publishes none of its codecs.
 */
public final class RegisterEnchantmentEffects {
    public static final String ID = "register_enchantment_effects";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterEnchantmentEffectsEvent";

    private RegisterEnchantmentEffects() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
