package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `player`'s client crossed `passage` (#3775), one of the player's level's, from `from` (its feet before), and the server is about to follow: the move to `from` passed the move checks and both ends are tracked for the player, and the server has not yet worked out where the player comes out. Set `cancel` and the server refuses the crossing (`PassageCrossRefusal::Vetoed`) and puts the player back at `from`, as a portal Immersive Portals' `canTeleportEntity` turns down does. A listener that removes the passage or teleports the player refuses it too. Server-side. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerPassageCross {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerPassageCross(java.lang.Object player, java.lang.Object passage, java.lang.Object from, java.lang.Boolean cancel, CallbackInfo ci);
}