package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `event` happened on mod `mod_id`'s panel (`native_panel_items`): the player's click, key or edit, or (`Search`, since version 2) the owner's own `panel_search` reaching its box, on the first frame that draws it, with no player edit. Since version 3 a left click on an item with nothing carried comes as `Clicked` when the button comes up without a drag, and a drag off the list ends as `Dropped`. Act on it when it is yours.
 */
public final class PanelEvent {
    public static final String ID = "panel_event";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PanelEventEvent";

    private PanelEvent() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
