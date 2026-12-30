package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The number of players with the mod container at `pos` of `dimension` open went from `previous` to `viewers` (vanilla's `ContainerOpenersCounter`, as a barrel keeps it): 0 to more than 0 is `onOpen`, back to 0 is `onClose`, any change `openerCountChanged`, so a block can show itself open while `viewers` is not 0. Incremented synchronously when a non-spectator opens the menu, decremented when it closes (including disconnect), and rechecked every five ticks while open, including copper golems in range. Rechecks also report unchanged counts. Zero crossings post container_open/container_close game events: the opening or closing player is the source, none on a recheck. Server-side; open/close runs with the player's state in place.
 */
public final class ModContainerViewers {
    public static final String ID = "mod_container_viewers";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ModContainerViewersEvent";

    private ModContainerViewers() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
