package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Which hearts the local player's health bar draws this frame (NeoForge's `PlayerHeartTypeEvent`, from `Hud.HeartType.forPlayer`): `kind` comes in as vanilla's pick (poisoned, else withered, else frozen when fully frozen, else normal); set it to draw another kind. This runs inside the vanilla `minecraft:player_health` body, after `gui_layer_pre`. A canceled or replaced layer does not fire this hook, and a wrapper fires it only by drawing the vanilla body. Only the heart sprites change, not the layout or the separate armour, food, vehicle-health or air layers. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface PlayerHeartType {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerHeartType(java.lang.Object kind, CallbackInfo ci);
}