package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `BlockBehaviour.useItemOn`: the block's own behaviour, with the held item, on either hand and both logical sides, after the `Block` phase. `None` defers to the template; `TryWithEmptyHand` selects `useWithoutItem` on the main hand, and `Pass` or `Fail` lets the item try its `useOn`. `Success` predicts a swing; `SuccessServer` and `Consume` do not. The client host allows reads and local effects, not server writes. A disabled owner's subscribed interaction passes without running the block template.
 */
@SideAnnotation(Side.BOTH)
public interface UseItemOn {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void useItemOn(java.lang.Object state, java.lang.Object click, java.util.Optional<java.lang.Object> answer, CallbackInfo ci);
}