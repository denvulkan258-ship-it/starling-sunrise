package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register factories for special item model types (NeoForge's `RegisterSpecialModelRendererEvent`). Called once at client startup, before resources load. The last registration of a type wins, including for vanilla's types. Each `minecraft:special` node is decoded and baked afresh on resource reload; the baked renderer submits to a scoped collector when the item is drawn. A listener that panics or incurs a phase refusal leaves the previous factories and replacement reports unchanged.
 */
public final class RegisterSpecialModelRenderer {
    public static final String ID = "register_special_model_renderer";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterSpecialModelRendererEvent";

    private RegisterSpecialModelRenderer() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
