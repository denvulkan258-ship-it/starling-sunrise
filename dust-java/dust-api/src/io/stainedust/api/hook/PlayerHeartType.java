package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Which hearts the local player's health bar draws this frame (NeoForge's `PlayerHeartTypeEvent`, from `Hud.HeartType.forPlayer`): `kind` comes in as vanilla's pick (poisoned, else withered, else frozen when fully frozen, else normal); set it to draw another kind. This runs inside the vanilla `minecraft:player_health` body, after `gui_layer_pre`. A canceled or replaced layer does not fire this hook, and a wrapper fires it only by drawing the vanilla body. Only the heart sprites change, not the layout or the separate armour, food, vehicle-health or air layers. Client-side.
 */
public final class PlayerHeartType {
    public static final String ID = "player_heart_type";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerHeartTypeEvent";

    private PlayerHeartType() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
