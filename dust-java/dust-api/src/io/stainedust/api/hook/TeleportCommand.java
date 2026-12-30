package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server entity is about to be teleported by `/tp` or `/teleport` (NeoForge's `EntityTeleportEvent.TeleportCommand`, in `TeleportCommand.performTeleport`, once per teleported entity): `dimension` is the level it arrives in, `entity` its network id, `from` its feet now and `to` where the command sends it. A mod may move `to` (a value that is not a number is ignored). Canceling leaves the entity where it is; the command still reports success. `entity_teleport` and `player_teleported` hear it after. Server-side. Diverges from upstream: new hook.
 */
public final class TeleportCommand {
    public static final String ID = "teleport_command";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:TeleportCommandEvent";

    private TeleportCommand() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
