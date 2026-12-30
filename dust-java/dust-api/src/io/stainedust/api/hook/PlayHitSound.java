package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Asked before a mining hit sound, including the initial hit, every fourth breaking tick, and the level-event route. Return Flow::Cancel when the part handled the sound through ClientHost and vanilla should stay silent. Otherwise vanilla plays the state's hit sound at (volume + 1) / 8 and pitch * 0.5. The position and face identify the current hit; sculk growth is outside this hook.
 */
public final class PlayHitSound {
    public static final String ID = "play_hit_sound";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "";

    private PlayHitSound() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
