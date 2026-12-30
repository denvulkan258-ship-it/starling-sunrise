package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `Item.releaseUsing` of `stack`: `entity` let it go with `time_left` ticks of its `use_duration` left, so it was held for `duration - time_left` (a bow-like item shoots by that charge). Set `used` as vanilla's return, and the stack's use cooldown starts (`ItemStack.releaseUsing`). After the vanilla item's own release, once `living_entity_use_item_stop` let it through. Both sides, as vanilla's: change the world only where this `Game` runs the world, not on a server's client. Vanilla's, with no NeoForge counterpart (`LivingEntityUseItemEvent.Stop` is `living_entity_use_item_stop`); `on_stop_using` hears every stop, this one included.
 */
public final class ReleaseUsing {
    public static final String ID = "release_using";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:ReleaseUsingEvent";

    private ReleaseUsing() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
