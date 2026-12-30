package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Containers exposed by linked slots of server player `player`'s open mod menu `menu` (`namespace:path`) at `pos`. The player's state is not swapped in. Push container positions to `links`, in order. The engine resolves distinct live lendable containers and refreshes their linked slots in the same tick. Asked each server tick only for open mod menu types declaring links, and dispatched only to subscribers. With no subscribers the linked-container tick does no work and allocates nothing. Silently skips `pos`, duplicate positions, and missing or non-lendable containers. First accepted occurrence wins, preserving answer order, with no separate container-count cap.
 */
public final class MenuLinks {
    public static final String ID = "menu_links";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:MenuLinksEvent";

    private MenuLinks() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
