package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `BlockBehaviour.useWithoutItem`: the captured state's empty-hand method, on the main hand of either logical side when the selected block-use result is `TryWithEmptyHand`, including from cancellation of the `Block` phase. `event.click.stack` still describes what the hand holds. `None` defers to the template; a supplied result replaces it. `Pass`, `Fail` and `TryWithEmptyHand` proceed to the item without retrying the empty method. Only `Success` predicts a swing; the client host allows reads and local effects. A disabled owner's subscribed interaction passes without running the block template.
 */
@SideAnnotation(Side.BOTH)
public interface UseWithoutItem {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void useWithoutItem(java.lang.Object state, java.lang.Object click, java.util.Optional<java.lang.Object> answer, CallbackInfo ci);
}