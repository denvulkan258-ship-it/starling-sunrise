package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register the categorical `minecraft:select` item model properties a mod adds (NeoForge's `RegisterSelectItemModelPropertyEvent`). Asked once at start on the client, before resources load. Use [`RegisterSelectItemModelPropertyEvent::register`] to bind each property identifier directly to its decode-time factory, which parses the `select` node's JSON object once on each load/reload and returns both the per-case `when` value decoder (`&Tag -> Result<T, String>`) and the per-stack categorical callback (`-> Option<T>`). Any valid [`Identifier`] (including `minecraft:`) is accepted; a later registration for the same id replaces the earlier one (last-writer-wins), and registering a built-in vanilla property id overrides that built-in when decoding item definitions.
 */
public final class RegisterSelectItemModelProperty {
    public static final String ID = "register_select_item_model_property";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterSelectItemModelPropertyEvent";

    private RegisterSelectItemModelProperty() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
