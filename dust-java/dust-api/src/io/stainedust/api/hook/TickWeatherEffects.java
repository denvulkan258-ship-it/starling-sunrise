package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Each client tick, before the client runs vanilla's per-tick weather effects (`ClientLevel.tickWeatherEffects`): the rain splash particles around the camera, the smoke where rain falls on lava, magma blocks and lit campfires, and the ambient rain sound. `dimension` is the level the client shows, `game_time` its clock, `camera` the camera's position and `rain` the rain level (0 when it isn't raining). Set `canceled` to skip all of it for this tick, the splash scan and the sound timer included, and run your own weather (NeoForge's `CustomWeatherEffectRenderer.tickRain` returning true). Asked every tick a level is shown, raining or not, and with the Sunrise Weather option off, which turns vanilla's effects off on its own. Client-side; the rain columns drawn each frame are not part of it.
 */
public final class TickWeatherEffects {
    public static final String ID = "tick_weather_effects";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:TickWeatherEffectsEvent";

    private TickWeatherEffects() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
