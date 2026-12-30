package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Sunrise hook: {@code register_entity_layers}.
 */
public final class RegisterEntityLayers {
    public static final String ID = "register_entity_layers";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 6;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterEntityLayersEvent";

    private RegisterEntityLayers() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
