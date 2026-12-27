package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player shearing a mob is about to do so. Set `cancel` to leave the mob and shears unchanged. The guest's state is swapped in. The listener may change the world: straight after it returns without cancelling, the game finds the mob again by its entity id and checks that it still exists, is not removed, and that the held stack keeps its item and count; if not, the click is spent and nothing is sheared.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerShearEntity {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void playerShearEntity(java.math.BigInteger player, java.lang.String name, java.lang.Integer entityid, java.lang.Boolean offhand, java.lang.Boolean cancel, CallbackInfo ci);
}