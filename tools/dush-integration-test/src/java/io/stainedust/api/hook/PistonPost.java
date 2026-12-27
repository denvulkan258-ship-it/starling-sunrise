package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On an authoritative server, the piston at `piston` pushed the blocks at `push` one step `direction` (`[0, 1, 0]` is up; pulling when it retracts, `extending` false) and destroyed those at `destroy` (NeoForge's `PistonEvent.Post`, at the end of `PistonBaseBlock.moveBlocks`, after the neighbour updates). It only hears; `piston_pre` is the veto. Server-side. Diverges from upstream: `piston_move` is split into `piston_pre` and `piston_post`.
 */
@SideAnnotation(Side.SERVER)
public interface PistonPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void pistonPost(java.lang.Object dimension, java.lang.Object piston, java.lang.Object direction, java.lang.Boolean extending, java.lang.Object push, java.lang.Object destroy, CallbackInfo ci);
}