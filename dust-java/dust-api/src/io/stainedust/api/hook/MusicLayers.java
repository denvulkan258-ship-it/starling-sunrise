package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The tracks to play over (or instead of) the music on this client, asked once a client tick: push a `MusicLayer` (a sound event, looped, and its volume, 0 to 1) for each. A layer eases to a new volume over up to two seconds, and one left out fades out and stops; layers that first appear in the same tick start together, so list every stem of a piece from the start, the silent ones at volume 0, and raise them (a fuller arrangement as a village grows). Their sound events should be `stream: true` in `sounds.json`.
 */
public final class MusicLayers {
    public static final String ID = "music_layers";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:MusicLayersEvent";

    private MusicLayers() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
