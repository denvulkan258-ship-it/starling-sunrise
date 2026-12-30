package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player pressed a mod menu's button (`clickMenuButton`), on the server. `subject` lends sequential access to the live resident block entity (when present) and the server `Host`: `subject.with_view(...)` returns `None` on a blockless menu or after the block entity is removed or replaced, while `subject.host()` and `subject.transaction(...)` stay usable on both. Mods may change the live block entity in place (each write is validated at the boundary) and the clicking player's carried stack. A panicking listener is contained and disabled for `menu_button` for the rest of the session, discarding its carried-stack edit and rolling back any open transaction. A panic in a different hook does not discard the cursor edit of a button callback that returns normally.
 */
public final class MenuButton {
    public static final String ID = "menu_button";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 5;
    public static final String OWNER_TRAIT = "MenuPart";
    public static final String EVENT = "event:MenuButtonEvent";

    private MenuButton() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
