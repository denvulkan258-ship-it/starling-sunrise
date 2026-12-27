package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A boat or minecart (`kind`, `minecraft:oak_boat`) moved since the last tick (`VehicleMoveEvent`): `from` and `to` are its positions, heard after the tick moved it. Once a tick for each vehicle that carries a server player, whose state is then swapped in (`host.players().acting_player()`, `PlayerRef::tell` and the item helpers reach them; `player` is their UUID), and for one a server player rode and left, until it has stood still for ten seconds (`player` is none, nobody is swapped in). It only hears. Cheap when nothing moves: one position compare a tick for each watched vehicle. Not heard: a vehicle moved before anyone rode it, a mount (horse, pig...) or a vehicle carrying only a mob. Server-side, in the level the vehicle is in.
 */
@SideAnnotation(Side.SERVER)
public interface VehicleMoved {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void vehicleMoved(java.util.Optional<java.math.BigInteger> player, java.lang.String kind, java.lang.Object from, java.lang.Object to, CallbackInfo ci);
}