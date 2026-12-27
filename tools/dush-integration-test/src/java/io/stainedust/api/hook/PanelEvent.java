package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `event` happened on mod `mod_id`'s panel (`native_panel_items`): the player's click, key or edit, or (`Search`, since version 2) the owner's own `panel_search` reaching its box, on the first frame that draws it, with no player edit. Since version 3 a left click on an item with nothing carried comes as `Clicked` when the button comes up without a drag, and a drag off the list ends as `Dropped`. Act on it when it is yours.
 */
@SideAnnotation(Side.CLIENT)
public interface PanelEvent {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void panelEvent(java.lang.String modid, java.lang.Object event, CallbackInfo ci);
}