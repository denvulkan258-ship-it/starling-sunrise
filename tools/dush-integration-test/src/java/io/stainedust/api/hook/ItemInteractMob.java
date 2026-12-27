package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `ItemStack.interactLivingEntity`: after ordinary entity interactions pass, for an alive native Mob and a nonempty stack in `hand`. Both logical sides answer independently. A consuming client result ends the hand loop; only Success swings there. SuccessServer and Consume consume without a client swing; Fail, Pass and TryWithEmptyHand fall through. A server-only answer leaves client off-hand prediction unchanged. ClientHost permits reads and local effects, not authoritative writes. Armor stands, other players and dragon parts are not covered. A client without this mod predicts vanilla here; the server corrects it.
 */
@SideAnnotation(Side.BOTH)
public interface ItemInteractMob {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void itemInteractMob(java.lang.Object hand, java.lang.Integer entity, java.lang.String kind, java.lang.Object stack, java.util.Optional<java.lang.Object> result, CallbackInfo ci);
}