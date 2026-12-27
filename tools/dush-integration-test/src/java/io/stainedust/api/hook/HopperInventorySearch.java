package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A hopper selected a container while searching for items to push or pull. Exactly one of `container` and `entity` identifies the target.
 */
@SideAnnotation(Side.SERVER)
public interface HopperInventorySearch {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void hopperInventorySearch(java.lang.Object hopper, java.util.Optional<java.lang.Object> container, java.util.Optional<java.lang.Integer> entity, CallbackInfo ci);
}