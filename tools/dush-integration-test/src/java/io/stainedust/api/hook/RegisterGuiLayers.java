package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register, wrap or replace a HUD layer with an owned draw callback (NeoForge's `RegisterGuiLayersEvent`). Asked once at client startup. The installed body runs between `gui_layer_pre` and `gui_layer_post` unless Pre cancels it. Use `event.layers.register(id, placement, Box::new(draw))` to insert a new slot, or `replace_layer` and `wrap_layer` to change an existing slot's body. `minecraft:player_health` is the heart slot only. Use `minecraft:air_level` as the `Above` anchor to place a layer above all status rows. A status replacement or wrapper runs even when the original body would not draw, including under F1. A listener sees its pending edits; they publish only after a successful return. A panic during registration, including while dropping a superseded staged body, disables that listener for the session and reports its mod in the log and client error toast.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterGuiLayers {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerGuiLayers(java.lang.Object layers, CallbackInfo ci);
}