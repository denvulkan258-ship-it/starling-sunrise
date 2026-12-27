package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An entity bounced off a block state this part is attached to (`Block.bounceOn`). `event.fall_distance` is the distance stored after fall handling, so a grounded boat can report zero. It fires only when the entity bounced, just before vanilla sets its movement. `event.movement` is the movement the bounce leaves it (`x`, `y`, `z`): change it to change what the entity keeps. It runs inside the entity's move, on the level random host: it reads blocks and draws the level's random in vanilla's order, but writes nothing. Runs on the server for players, mobs and other bodies that bounce in the base move.
 */
@SideAnnotation(Side.SERVER)
public interface BounceOn {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void bounceOn(java.lang.String dimension, java.lang.Integer entity, java.lang.String kind, java.lang.Object state, java.lang.Object pos, java.lang.Double falldistance, java.lang.Object movement, CallbackInfo ci);
}