package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The authoritative server tick's phases: `ServerTickStart` before any level is ticked (NeoForge's `ServerTickEvent.Pre`), `ServerTickEnd` after the last (`.Post`). Runs on integrated and dedicated servers only. To read a loaded block, resolve the dimension with `host.level(dimension)` and call `level.block_state(host, pos)` on the returned handle. A paused pass fires nothing; a frozen world carries `world_running` false except during a requested step. `host.server_has_time()` says whether optional work still fits before the next tick is due (`ServerTickEvent.hasTime`).
 */
@SideAnnotation(Side.SERVER)
public interface ServerTick {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void serverTick(java.lang.Object context, java.lang.Object phase, CallbackInfo ci);
}