package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On an authoritative server, the piston at `piston` is about to push the blocks at `push` one step `direction` (`[0, 1, 0]` is up; pulling when it retracts, `extending` false) and destroy those at `destroy` (NeoForge's `PistonEvent.Pre`, in `PistonBaseBlock.moveBlocks`, once its structure resolved). Set `canceled` and nothing moves, as when the structure can't; a sticky piston then retracts without its block, and clients are sent the blocks rather than the retraction to replay. Diverges from upstream: `piston_move` is renamed to `piston_pre`, and `piston_post` is new.
 */
@SideAnnotation(Side.SERVER)
public interface PistonPre {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void pistonPre(java.lang.Object dimension, java.lang.Object piston, java.lang.Object direction, java.lang.Boolean extending, java.lang.Object push, java.lang.Object destroy, java.lang.Boolean canceled, CallbackInfo ci);
}