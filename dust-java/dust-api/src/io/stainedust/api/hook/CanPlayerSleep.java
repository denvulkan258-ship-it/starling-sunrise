package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A server player tries to sleep in the bed whose head is at `pos` (NeoForge's `CanPlayerSleepEvent`, vanilla's `ServerPlayer.startSleepInBed`). `problem` is what vanilla found, first problem only: `too_far_away`, `obstructed`, `not_possible_now` (not night or thunder, the bed rule), `not_safe` (monsters near), or `None`. A mod may set `None` to let the player sleep anyway, or one of those names (`other_problem` refuses without a message) to refuse. The spawn point is set before it fires, as in vanilla, only when vanilla found no problem. After it, `player_bed_enter` still fires and may cancel. Server-side.
 */
public final class CanPlayerSleep {
    public static final String ID = "can_player_sleep";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:CanPlayerSleepEvent";

    private CanPlayerSleep() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
