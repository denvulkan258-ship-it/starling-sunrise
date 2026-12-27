package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An interaction mapping is about to act on the tick's crosshair target. `attempt` distinguishes a queued press from held use or mining. Use asks for each hand tried, main first. Cancelling the main hand ends the click. Attack and use honour `swing_hand` independently: it governs only the acting player's own screen. False suppresses natural local swings; true preserves natural no-swing outcomes. A cancelled use with true requests a local swing only: neither a use packet nor a swing packet is sent, so observers see no swing. An uncancelled use sends no extra client swing packet: observers see the server's success swing, regardless of this flag. Attack and mining swing packets also honour the item swing veto. Pick only vetoes its packet and never swings. Fires on the window client.
 */
@SideAnnotation(Side.CLIENT)
public interface InteractionKeyMappingTriggered {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void interactionKeyMappingTriggered(java.lang.Object key, java.lang.Object hand, java.lang.Object attempt, java.lang.Boolean swinghand, java.lang.Boolean canceled, CallbackInfo ci);
}