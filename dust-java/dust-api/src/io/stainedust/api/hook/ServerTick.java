package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The authoritative server tick's phases: `ServerTickStart` before any level is ticked (NeoForge's `ServerTickEvent.Pre`), `ServerTickEnd` after the last (`.Post`). Runs on integrated and dedicated servers only. To read a loaded block, resolve the dimension with `host.level(dimension)` and call `level.block_state(host, pos)` on the returned handle. A paused pass fires nothing; a frozen world carries `world_running` false except during a requested step. `host.server_has_time()` says whether optional work still fits before the next tick is due (`ServerTickEvent.hasTime`).
 */
public final class ServerTick {
    public static final String ID = "server_tick";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ServerTickEvent";

    private ServerTick() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
