package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A boat or minecart (`kind`, `minecraft:oak_boat`) moved since the last tick (`VehicleMoveEvent`): `from` and `to` are its positions, heard after the tick moved it. Once a tick for each vehicle that carries a server player, whose state is then swapped in (`host.players().acting_player()`, `PlayerRef::tell` and the item helpers reach them; `player` is their UUID), and for one a server player rode and left, until it has stood still for ten seconds (`player` is none, nobody is swapped in). It only hears. Cheap when nothing moves: one position compare a tick for each watched vehicle. Not heard: a vehicle moved before anyone rode it, a mount (horse, pig...) or a vehicle carrying only a mob. Server-side, in the level the vehicle is in.
 */
public final class VehicleMoved {
    public static final String ID = "vehicle_moved";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:VehicleMovedEvent";

    private VehicleMoved() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
