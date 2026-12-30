package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An entity mounts or dismounts a vehicle (NeoForge's `EntityMountEvent`, posted from `Entity.startRiding` and `removeVehicle`): `entity` of type `kind` (`minecraft:player`, `minecraft:zombie`) in the server level `dimension`, getting on (`mounting`) or off the `vehicle` of type `vehicle_kind` (`minecraft:oak_boat`, `minecraft:minecart`, `minecraft:horse`, `minecraft:cushion`). Set `canceled` and it does not: a player stays where they were, a mob does not board, a `/ride` fails, and a rider whose dismount is canceled keeps riding. Players hear boarding and dismounts by input, `/ride`, hits, bucking, teleport or spectator mode; mobs hear boarding and dismounts (jockeys, ravager raiders, `/ride`, hits), including removal cleanup. The departing rider's own dismount is asked first, then its direct passengers in passenger-list order. The removed vehicle is no longer a valid handle or query result during these callbacks. A Mob's canceled dismount keeps the relationship with a removed boat, cart or mob; each later dismount asks again. A resident Mob retries immediately before its next eligible entity tick: its chunk must be entity-ticking and its tick must not have been canceled. A server player retries on its next vehicle tick. Either can be later in the same world tick. A rejected, nonresident passenger does not autonomously tick or retry. A mob riding a player is compulsorily ejected on save, logout, death or dimension change: the dismount notifies this hook, but cancellation cannot keep the mob aboard. Loading a save does not notify. A mob that boards a boat by touching it is checked again after the hook returns without canceling: the boat is found again by id (gone: the contact pass for that boat ends), its passengers are counted again, and the mob must still exist, not be removed and not already ride; a full boat or an unfit mob skips that mob. A player who sits on a cushion has the cushion found again by id after the board and dismount checks: gone, the click is spent and the player is not seated. Server-side.
 */
public final class EntityMount {
    public static final String ID = "entity_mount";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:EntityMountEvent";

    private EntityMount() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
