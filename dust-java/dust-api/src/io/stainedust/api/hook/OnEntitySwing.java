package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `IItemExtension.onEntitySwing`: the player in place (`entity`, its `Entity.getId` when known) is about to swing `stack` in `hand`: where `LivingEntity.swing` starts, for an attack, a use or a swing the server asked for. Set `canceled` and no swing starts: no animation and no swing packet. Only the `ItemPart`s attached to `stack`'s item are asked. Both sides, as vanilla's: answer the same on both, and change the world only where this `Game` runs the world, not on a server's client. Read the borrowed stack with `get`; call `project` only to keep an owned copy.
 */
public final class OnEntitySwing {
    public static final String ID = "on_entity_swing";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:OnEntitySwingEvent";

    private OnEntitySwing() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
