package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Where a mod's vehicle puts one of its passengers: vanilla's `Entity.positionRider(Entity, MoveFunction)`, which a vehicle class overrides to place its riders (Create's contraption and seat entities do). The part is attached to the vehicle's own entity type, and only the mod that declares that type may attach it: a `rider_position` part on another mod's type, or on a vanilla type, refuses the load, so each type has one answer. Asked where Sunrise seats a passenger of a mod-declared general entity (`vehicle`) on both sides: the server's tick, and the client's own simulation of the ride. Vanilla asks `positionRider` once per tick, at the tick's end; renderers interpolate between the positions two ticks leave. `passenger` is any rider (a mob, a general entity or a player); read its kind, position and attachments through `host`, which says nothing it could not tell on both sides. `Some(position)` is the passenger's world position (its feet, `Entity.position`), used as it is. `None` keeps vanilla's placement: the vehicle's passenger attachment turned by its yaw, less the passenger's own vehicle attachment. A vehicle type with no part gets that placement, and a vanilla vehicle is never asked. A component that is not finite is refused, and vanilla's placement stands for that call. The answer is never sent: both sides compute it, so a mod that places a player needs the mod on both sides and answers from what both know that tick; the server keeps vanilla's movement checks and its position wins. The host is the read-only one: a listener runs on replayed ticks and must be a pure function of its inputs.
 */
public final class RiderPosition {
    public static final String ID = "rider_position";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private RiderPosition() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
