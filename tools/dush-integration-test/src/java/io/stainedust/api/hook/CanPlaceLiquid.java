package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `LiquidBlockContainer.canPlaceLiquid`: may the block at `pos` take `fluid`? The first answering `BlockPart` returns `Some(true)` to accept as a container on any template, or `Some(false)` to refuse as a container. `None` leaves it to the next part, then to the template. A bucket may still replace a replaceable block, or try the block beside the hit. A player's bucket lends that player as `user`, including during client prediction. The fluid utility lends its optional player; dispensers and spreading fluid lend `None`. The host is read-only on both sides. Answer from its reads, not from side effects.
 */
@SideAnnotation(Side.BOTH)
public interface CanPlaceLiquid {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void canPlaceLiquid(java.lang.Object pos, java.lang.Object state, java.lang.Object fluid, java.util.Optional<java.lang.Object> user, java.util.Optional<java.lang.Boolean> answer, CallbackInfo ci);
}