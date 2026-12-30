package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `MobDespawnEvent`: the mob `mob` (of type `kind`, at `pos`) is about to run `Mob.checkDespawn`, which fires once per tick for every mob on the entity tick list (its chunk is entity-ticking, which player tickets give across the whole view distance), persistent ones and peaceful-mode ones included. A listed mob beyond the simulation distance is checked without being ticked; a mob in a loaded chunk that is not entity-ticking is neither checked nor told. The hook is told while the game has lent its mob list to the tick, so `mob` resolves through the tick's own read view (#795): the ticking mob itself, and the other present mobs in its tick snapshot, are readable through the host. The ticking mob is read directly; an already-ticked peer exposes its post-turn state and a not-yet-ticked peer its pre-turn state. A mob spawned during the pass does not resolve in this scoped view until the next pass. Removed mobs do not resolve; a dead-but-present mob is not a removed mob. This is the scoped read-host first step for #795, not an in-place ownership redesign. `kind` and `pos` stay as plain data for listeners that only need them. Set `result`: `Allow` discards the mob now, `Deny` keeps it this tick, and `Default` (the starting value) leaves vanilla's rules to decide. Anything but `Default` skips vanilla's checks, including the `nextInt(800)` draw of the idle-despawn roll, so the hook fires before that draw: a mob a mod denies does not consume it. A listener is a pure function of its inputs, because the hook fires on replayed ticks. The wither and the ender dragon override `checkDespawn` without `super`, so the event is not fired for them. Server-side. Tick-time effect: one `listened` branch per mob per tick with no listeners.
 */
public final class MobDespawn {
    public static final String ID = "mob_despawn";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:MobDespawnEvent";

    private MobDespawn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
