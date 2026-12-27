package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player left-clicks the block `state` at `pos`, `face` the face hit (`[0, 1, 0]` is the top): where `ServerPlayerGameMode.handleBlockBreakAction` takes a dig's start, after its reach, spawn protection and world border checks, before `Block.attack` (a note block plays) or a creative break. Set `canceled` to ignore the click: the block isn't attacked, dug or broken on the server, and the player's client gets it back (its own predicted crack still shows to the clicking player). Server-side, for every player of the world (the helpers read the acting one).
 */
@SideAnnotation(Side.SERVER)
public interface LeftClickBlock {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void leftClickBlock(java.lang.Object pos, java.lang.Object face, java.lang.Object state, java.lang.Boolean canceled, CallbackInfo ci);
}