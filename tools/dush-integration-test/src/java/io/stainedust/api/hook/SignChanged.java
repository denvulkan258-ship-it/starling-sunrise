package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player finished editing a sign: `ServerGamePacketListenerImpl.updateSignText` has taken their update packet and every check has passed (they were editing that sign, within reach, the sign is not waxed), right before the lines go on the sign. `pos` in `dimension`, the `front` or back side, and the four `lines` as written, plain text with the formatting codes still in (vanilla strips them afterwards). Rewrite `lines` (made four lines again) and that is what the sign gets, or set `cancel` and the sign keeps its old text. With the player's state swapped in, so `PlayerRef::tell` and the helpers that act on the player reach them. Once for each update a player sends on a server. Not told: the host's own editing of a sign on a LAN or single-player world (the editor writes into their world directly), and the sign changes that are no edit of the text (dyeing, glow ink, waxing, `/data`, `/setblock`, or a mod using `BlockEntityRef::replace_data`).
 */
@SideAnnotation(Side.SERVER)
public interface SignChanged {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void signChanged(java.math.BigInteger player, java.lang.String name, java.lang.String dimension, java.lang.Object pos, java.lang.Boolean front, java.util.List<java.lang.String> lines, java.lang.Boolean cancel, CallbackInfo ci);
}