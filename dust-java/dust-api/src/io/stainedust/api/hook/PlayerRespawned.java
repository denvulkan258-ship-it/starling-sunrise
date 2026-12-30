package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `player` (`name`) respawned (NeoForge's `PlayerRespawnEvent`): at the end of `PlayerList.respawn`, after placement and initial synchronization, with the replacement in scope. `end_conquered` is true after the End credits (the player keeps health, food and experience), false after death. An ordinary End portal teleport does not fire this hook. Server-side.
 */
public final class PlayerRespawned {
    public static final String ID = "player_respawned";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerRespawnedEvent";

    private PlayerRespawned() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
