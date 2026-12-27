package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The number of players with the mod container at `pos` of `dimension` open went from `previous` to `viewers` (vanilla's `ContainerOpenersCounter`, as a barrel keeps it): 0 to more than 0 is `onOpen`, back to 0 is `onClose`, any change `openerCountChanged`, so a block can show itself open while `viewers` is not 0. Incremented synchronously when a non-spectator opens the menu, decremented when it closes (including disconnect), and rechecked every five ticks while open, including copper golems in range. Rechecks also report unchanged counts. Zero crossings post container_open/container_close game events: the opening or closing player is the source, none on a recheck. Server-side; open/close runs with the player's state in place.
 */
@SideAnnotation(Side.SERVER)
public interface ModContainerViewers {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void modContainerViewers(java.lang.String dimension, java.lang.Object pos, java.lang.Integer viewers, java.lang.Integer previous, CallbackInfo ci);
}