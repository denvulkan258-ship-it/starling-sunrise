package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Client-side evaluation of a mod's namespaced conditional item model property. Set value only for a property your mod owns; unhandled properties stay false. The owned stack snapshot is the one being resolved, including nested bundle items. `bundle_selected` is the runtime bundle selection index; -1 means none.
 */
public final class ItemModelProperty {
    public static final String ID = "item_model_property";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ItemModelPropertyEvent";

    private ItemModelProperty() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
