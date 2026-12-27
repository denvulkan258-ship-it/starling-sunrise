package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server entity is about to be placed by `/spreadplayers` (NeoForge's `EntityTeleportEvent.SpreadPlayersCommand`, vanilla's `SpreadPlayersCommand.setPlayerPositions`): once per entity, after the spread worked out its spot. `entity` is its network id, `player` its UUID (None for a non-player), `from` where it stands and `target` the spot. A mod may move `target` (a value that is not a number is ignored). Canceling leaves the entity where it is; the spread's other entities, its random draws and its feedback are unchanged.
 */
@SideAnnotation(Side.SERVER)
public interface SpreadPlayersTeleport {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void spreadPlayersTeleport(java.lang.String dimension, java.lang.Integer entity, java.util.Optional<java.math.BigInteger> player, java.lang.Object from, java.lang.Object target, java.lang.Boolean cancel, CallbackInfo ci);
}