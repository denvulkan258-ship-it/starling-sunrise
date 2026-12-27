package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player changed an item frame after its contents or rotation changed. `action` is `put`, `rotate`, `remove_item` or `break`; `item` is empty when no item remains, and `rotation` is the resulting step. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerItemFrameChange {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerItemFrameChange(java.math.BigInteger player, java.lang.String name, java.lang.Integer entityid, java.lang.String action, java.lang.String item, java.lang.Byte rotation, CallbackInfo ci);
}