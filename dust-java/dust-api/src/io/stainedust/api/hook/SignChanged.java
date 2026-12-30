package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player finished editing a sign: `ServerGamePacketListenerImpl.updateSignText` has taken their update packet and every check has passed (they were editing that sign, within reach, the sign is not waxed), right before the lines go on the sign. `pos` in `dimension`, the `front` or back side, and the four `lines` as written, plain text with the formatting codes still in (vanilla strips them afterwards). Rewrite `lines` (made four lines again) and that is what the sign gets, or set `cancel` and the sign keeps its old text. With the player's state swapped in, so `PlayerRef::tell` and the helpers that act on the player reach them. Once for each update a player sends on a server. Not told: the host's own editing of a sign on a LAN or single-player world (the editor writes into their world directly), and the sign changes that are no edit of the text (dyeing, glow ink, waxing, `/data`, `/setblock`, or a mod using `BlockEntityRef::replace_data`).
 */
public final class SignChanged {
    public static final String ID = "sign_changed";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:SignChangedEvent";

    private SignChanged() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
