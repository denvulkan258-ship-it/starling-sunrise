package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The player's item was used up or broke. `original` is the complete stack before the use or durability loss, including count, damage and components. `hand` is the hand it was in, or None for worn equipment and ammunition consumed from the inventory. `player` and `player_entity_id` identify the acting player, including the local host. Listen only, after consumption or the break has applied and before a use remainder is installed. A mining break notifies after block drops. Both sides hear their own actions; the client does not report a break inferred from an equipment status packet. Partial consumption, refused actions and creative use that preserves the stack do not fire.
 */
@SideAnnotation(Side.BOTH)
public interface PlayerDestroyItem {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerDestroyItem(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.Object original, java.util.Optional<java.lang.Object> hand, CallbackInfo ci);
}