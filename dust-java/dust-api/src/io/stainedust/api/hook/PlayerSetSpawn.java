package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `PlayerSetSpawnEvent`: a server player's respawn point is about to be set (`ServerPlayer.setRespawnPosition`), once for each call vanilla makes: every sleep in a bed (the same bed too, which refreshes its angle), an anchor that is a new point, `/spawnpoint`, and the copy to the replacement after `player_clone` when `player_respawn_position` allows copying (by default unless the saved block was missing). `pos` is the block position and `dimension` its level; `pos` is none when no point is set. `forced` is `/spawnpoint`'s flag. Cancel to keep the current point, including a point already set on the replacement by a clone listener. `player_entity_id` is the server's entity id for the player. Server-side.
 */
public final class PlayerSetSpawn {
    public static final String ID = "player_set_spawn";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerSetSpawnEvent";

    private PlayerSetSpawn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
