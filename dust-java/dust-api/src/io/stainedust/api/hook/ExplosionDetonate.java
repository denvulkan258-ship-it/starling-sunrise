package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * An explosion at `center` in `dimension` (`minecraft:overworld`) is about to break `blocks` and reach `entities`: `ServerExplosion.explode` with its `toBlow`, before any block or entity is hit. Listeners may remove positions to spare them (they keep their block and get no fire), add positions, or reorder the list (`ExplosionEvent.Detonate`). `entities` is `getEntities(source, box)`: every entity in the box the centre ± (2 × radius + 1), in walk order, without the exploding source, those that will ignore the blast included — the entity-list walk, then the item frames, paintings, cushions and end crystals it misses. Take one out and it is neither hurt nor pushed, and `explosion_knockback` is not asked for it; one a mod adds is walked as any other, and the list the listeners leave controls membership, subject to the usual distance, exposure and per-kind immunity checks. Order controls the ordinary-storage walk only, not global effect order: crystals/dragon and players run in separate earlier passes, and decorations run last in storage order. Block positions are shuffled before destruction, so their list order is not destruction order either. Server-side.
 */
public final class ExplosionDetonate {
    public static final String ID = "explosion_detonate";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ExplosionDetonateEvent";

    private ExplosionDetonate() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
