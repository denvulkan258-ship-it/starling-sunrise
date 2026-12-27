package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A server player places a hanging entity: an item frame (`minecraft:item_frame`, `minecraft:glow_item_frame`), a painting (`minecraft:painting`) or a leash knot (`minecraft:leash_knot`, when a lead is tied to a fence that has none yet), `kind` its entity type and `pos` the block it takes (the fence's for a knot). Where `HangingEntityItem.useOn` and `LeadItem.useOn` create it, once it is known to fit and before anything is placed or used up. Set `cancel` and nothing is placed: the item stays in the player's hand. The player's state is swapped in, so `PlayerRef::tell` answers them. Only for guests of a server; `/summon`, a dispenser and the game's own player are not heard, nor is a lead tied to a mob or a boat.
 */
@SideAnnotation(Side.SERVER)
public interface HangingPlace {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void hangingPlace(java.math.BigInteger player, java.lang.String name, java.lang.String kind, java.lang.Object pos, java.lang.Boolean cancel, CallbackInfo ci);
}