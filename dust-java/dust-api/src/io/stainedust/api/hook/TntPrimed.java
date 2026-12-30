package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * TNT at `pos` is about to be lit (primed): a flint and steel or a fire charge on it, fire burning it, a redstone signal, an arrow, or a dispenser's flint and steel or TNT item. `player` is the server player whose click lit it, with their state swapped in (so `PlayerRef::tell` answers them), None when no player is behind it (fire, redstone, an arrow, a dispenser). Set `cancel` and it is not primed: a TNT block stays where it is (one that fire or a signal had already taken out is put back, without a block update), a dispenser's TNT item stays in it. Not asked: TNT set off by a blast (`explosion_detonate` spares blocks), a TNT minecart and a sulfur cube. Server-side and in single player.
 */
public final class TntPrimed {
    public static final String ID = "tnt_primed";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private TntPrimed() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
