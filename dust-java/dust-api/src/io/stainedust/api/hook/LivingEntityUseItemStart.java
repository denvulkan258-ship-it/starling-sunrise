package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `LivingEntityUseItemEvent.Start`: `entity` starts using `stack` in `hand` (`LivingEntity.startUsingItem`), for `duration` ticks (`use_duration`'s answer). `entity` is the user's `Entity.getId`: a player's (the acting one, `host.players().acting_player()`, on the server; the local player on a server's client) or a mob's; a mob fires it only for `LivingRef::start_using_item`. Change `duration` (consumables, potions, spyglasses and mods' items count to it; below 0 refuses the use, and 0 runs it out on its first tick, as `living_entity_use_item_tick` running it out, unless the item's own is 0 already), or set `canceled` and the use doesn't start. Both sides, as vanilla's: on the server for every player of the world, and on a server's client for the uses it predicts. Answer the same on both, and change the world only on the server (`native_window` is false there), not on a server's client.
 */
public final class LivingEntityUseItemStart {
    public static final String ID = "living_entity_use_item_start";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LivingEntityUseItemStartEvent";

    private LivingEntityUseItemStart() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
