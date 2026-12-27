package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An item frame (`minecraft:item_frame`, `minecraft:glow_item_frame`) or a painting (`minecraft:painting`), `kind` its entity type and `pos` the block it hangs in, is about to break: a server player's hit (`player`, their state swapped in, so `PlayerRef::tell` answers them), a blast, or the wall it hangs on gone (`player` None for both). Where `BlockAttachedEntity.hurtServer` and its survival check would kill it, before anything drops or sounds. Set `cancel` and it stays, as it was. A hit that only takes the item out of a frame does not break the frame and is not asked. The game's own player's hit is not asked, nor is `/kill`. The listener may change the world: straight after it returns without cancelling, the game finds the frame or painting again by its entity id; if it is gone, or an empty frame being broken now holds an item, nothing breaks and nothing is removed.
 */
@SideAnnotation(Side.SERVER)
public interface HangingBreak {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void hangingBreak(java.util.Optional<java.math.BigInteger> player, java.lang.String kind, java.lang.Object pos, java.lang.Boolean cancel, CallbackInfo ci);
}