package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An entity leaves a level `dimension` on either logical side (NeoForge's `EntityLeaveLevelEvent`, vanilla's `EntityCallbacks.onTrackingEnd`): - **Server (`HostSide::Server`)**: when an entity is removed for any reason (picked up, merged, despawned, burnt, blown up, killed, taken by a hopper or a mob, gone through a portal) or its chunk unloads, a level closing with nobody in it included. Not for the entities still loaded when the server stops, as in vanilla. Inside a transaction (`Host::transaction`) opened in the entity's own level an entity's removal takes effect, and this hook fires, at that transaction's root commit, not at the removal call (an entity in another level, as by a command run `in` it, leaves at once). An aborted transaction removes nothing and tells nothing. An entity the transaction spawned and removed is never told to join, so it never leaves. - **Client (`HostSide::Client`)**: when the client level stops tracking an entity (`ClientboundRemoveEntitiesPacket` / `RemoveEntities`, or when the client level is replaced or closed on dimension change or disconnect), after the entity has been removed from the client level's lists. `entity` is its ID and `kind` its type (`minecraft:item`, `minecraft:zombie`); it is no longer in the level's lists. It only hears. Check `host` (`HostSide::Server` vs `HostSide::Client`) and `kind`.
 */
public final class EntityLeaveLevel {
    public static final String ID = "entity_leave_level";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:EntityLeaveLevelEvent";

    private EntityLeaveLevel() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
