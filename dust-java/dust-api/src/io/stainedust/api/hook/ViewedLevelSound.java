package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A sound of a level the server opened for viewing (#3716) reached this client, and the client asks where in the player's own level to play it. `level` is the viewed level's handle (what `host.level` gives for it) and `position` the sound's position there; `sound`, `source` and `seed` are the server's. `play_at` starts as None, and a sound left None is not played. Set it to a position in the player's level and the sound plays there, as the player's own level plays a sound packet (no distance delay), with the `volume` and `pitch` the listeners leave and the same seed. A non-finite `play_at` is not a placement. Volume and pitch are passed to the sound engine without a separate veto. Only a server of `sunrise:levels` revision 3 sends these. A sound bound to an entity of the viewed level has that entity's position there and plays at `play_at` without following it. Sounds of the player's own level ask `play_level_sound_at_position` and `play_level_sound_at_entity`, never this hook. With no listener the sound is dropped after one check, with nothing decoded or allocated. Client-side. Diverges from upstream: new hook, a Sunrise addition with no NeoForge counterpart.
 */
public final class ViewedLevelSound {
    public static final String ID = "viewed_level_sound";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ViewedLevelSoundEvent";

    private ViewedLevelSound() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
