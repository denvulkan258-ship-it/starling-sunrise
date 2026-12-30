package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `ItemStack.interactLivingEntity`: after ordinary entity interactions pass, for an alive native Mob and a nonempty stack in `hand`. Both logical sides answer independently. A consuming client result ends the hand loop; only Success swings there. SuccessServer and Consume consume without a client swing; Fail, Pass and TryWithEmptyHand fall through. A server-only answer leaves client off-hand prediction unchanged. ClientHost permits reads and local effects, not authoritative writes. Armor stands, other players and dragon parts are not covered. A client without this mod predicts vanilla here; the server corrects it.
 */
public final class ItemInteractMob {
    public static final String ID = "item_interact_mob";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:ItemInteractMobEvent";

    private ItemInteractMob() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
