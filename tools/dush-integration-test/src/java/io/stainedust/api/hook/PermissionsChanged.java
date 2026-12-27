package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `PermissionsChangedEvent`: the operator list is about to give player `player` (`name`) the permission level `new` in place of `old`, through `PlayerList.op` (`/op`, the console's `op`, the management API's `operators/add` and `operators/set`) or `PlayerList.deop` (`/deop` and the same on the console and the management API; `new` is then `All`). Set `cancel` and the list keeps the old level. The player need not be online: `player_entity_id` is their server entity id when they are. Clearing the list (`operators/clear`) is not a call to either, as in vanilla. Dedicated servers only; a single-player world has no operator list. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PermissionsChanged {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void permissionsChanged(java.math.BigInteger player, java.util.Optional<java.lang.Integer> playerentityid, java.lang.String name, java.lang.Object old, java.lang.Object _new, java.lang.Boolean cancel, CallbackInfo ci);
}