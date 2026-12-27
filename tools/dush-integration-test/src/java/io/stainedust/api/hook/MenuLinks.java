package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Containers exposed by linked slots of server player `player`'s open mod menu `menu` (`namespace:path`) at `pos`. The player's state is not swapped in. Push container positions to `links`, in order. The engine resolves distinct live lendable containers and refreshes their linked slots in the same tick. Asked each server tick only for open mod menu types declaring links, and dispatched only to subscribers. With no subscribers the linked-container tick does no work and allocates nothing. Silently skips `pos`, duplicate positions, and missing or non-lendable containers. First accepted occurrence wins, preserving answer order, with no separate container-count cap.
 */
@SideAnnotation(Side.SERVER)
public interface MenuLinks {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void menuLinks(java.math.BigInteger player, java.lang.String menu, java.lang.Object pos, java.util.List<java.lang.Object> links, CallbackInfo ci);
}