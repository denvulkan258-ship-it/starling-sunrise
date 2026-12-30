package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `player`'s client crossed `passage` (#3775), one of the player's level's, from `from` (its feet before), and the server is about to follow: the move to `from` passed the move checks and both ends are tracked for the player, and the server has not yet worked out where the player comes out. Set `cancel` and the server refuses the crossing (`PassageCrossRefusal::Vetoed`) and puts the player back at `from`, as a portal Immersive Portals' `canTeleportEntity` turns down does. A listener that removes the passage or teleports the player refuses it too. Server-side. Diverges from upstream: new hook.
 */
public final class PlayerPassageCross {
    public static final String ID = "player_passage_cross";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PlayerPassageCross() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
