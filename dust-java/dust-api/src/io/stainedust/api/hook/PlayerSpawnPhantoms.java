package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `PlayerSpawnPhantomsEvent`: the phantom spawner is about to decide whether to try a spawn near a non-spectator server player, before its difficulty and rest rolls. `result` starts empty, meaning `Default` (skylight and sea level check); `Allow` skips that check and `Deny` stops the attempt. `phantoms` starts with a randomly drawn group size; set it to override the count. Without mods the original draw order is kept.
 */
public final class PlayerSpawnPhantoms {
    public static final String ID = "player_spawn_phantoms";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:PlayerSpawnPhantomsEvent";

    private PlayerSpawnPhantoms() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
