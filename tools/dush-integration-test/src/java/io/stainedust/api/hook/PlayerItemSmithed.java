package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `PlayerEvent.ItemSmithedEvent`: a server player took `result` from a smithing table (`SmithingMenu.onTake`, or `onQuickCraft` for a shift-click): `player` is their UUID and `player_entity_id` their network id, `inputs` the template, base and addition as they were before the take used them (`None` for an empty slot). It comes once the click is done, so the menu already holds the used inputs, but before the table sounds. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerItemSmithed {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerItemSmithed(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.Object inputs, java.lang.Object result, CallbackInfo ci);
}