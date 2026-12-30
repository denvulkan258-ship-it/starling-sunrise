package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register the numeric `minecraft:range_dispatch` item model properties a mod adds (NeoForge's `RegisterRangeSelectItemModelPropertyEvent`). Asked once at start on the client, before resources load. Use [`RegisterRangeSelectItemModelPropertyEvent::register`] to bind each property identifier directly to its decode-time factory, which parses the `range_dispatch` node's JSON object once on each load/reload and returns the per-stack numeric callback. Any valid `<namespace>:<path>` identifier (including `minecraft:`) is accepted; a later registration for the same id replaces the earlier one (last-writer-wins), and registering a built-in vanilla property id overrides that built-in when decoding item definitions.
 */
public final class RegisterRangeSelectItemModelProperty {
    public static final String ID = "register_range_select_item_model_property";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterRangeSelectItemModelPropertyEvent";

    private RegisterRangeSelectItemModelProperty() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
