package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register, wrap or replace a HUD layer with an owned draw callback (NeoForge's `RegisterGuiLayersEvent`). Asked once at client startup. The installed body runs between `gui_layer_pre` and `gui_layer_post` unless Pre cancels it. Use `event.layers.register(id, placement, Box::new(draw))` to insert a new slot, or `replace_layer` and `wrap_layer` to change an existing slot's body. `minecraft:player_health` is the heart slot only. Use `minecraft:air_level` as the `Above` anchor to place a layer above all status rows. A status replacement or wrapper runs even when the original body would not draw, including under F1. A listener sees its pending edits; they publish only after a successful return. A panic during registration, including while dropping a superseded staged body, disables that listener for the session and reports its mod in the log and client error toast.
 */
public final class RegisterGuiLayers {
    public static final String ID = "register_gui_layers";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 6;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterGuiLayersEvent";

    private RegisterGuiLayers() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
