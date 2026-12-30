package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `PermissionsChangedEvent`: the operator list is about to give player `player` (`name`) the permission level `new` in place of `old`, through `PlayerList.op` (`/op`, the console's `op`, the management API's `operators/add` and `operators/set`) or `PlayerList.deop` (`/deop` and the same on the console and the management API; `new` is then `All`). Set `cancel` and the list keeps the old level. The player need not be online: `player_entity_id` is their server entity id when they are. Clearing the list (`operators/clear`) is not a call to either, as in vanilla. Dedicated servers only; a single-player world has no operator list. Server-side.
 */
public final class PermissionsChanged {
    public static final String ID = "permissions_changed";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PermissionsChangedEvent";

    private PermissionsChanged() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
