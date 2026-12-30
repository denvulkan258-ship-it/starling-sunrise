package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player started spectating `entity_id`, after their camera moved to it (`ServerPlayer.setCamera` with a new target: a spectator's click or `/spectate`) and their client was told. Heard once per change of target, not again while the camera follows it. The mirror of `player_stop_spectating_entity`.
 */
public final class PlayerStartSpectatingEntity {
    public static final String ID = "player_start_spectating_entity";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerStartSpectatingEntityEvent";

    private PlayerStartSpectatingEntity() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
