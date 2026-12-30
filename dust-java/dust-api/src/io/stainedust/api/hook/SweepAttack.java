package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `SweepAttackEvent`: a player's damaging melee hit on a `target` (`minecraft:zombie`, `minecraft:oak_boat`) is about to sweep or not, after `critical_hit`. `vanilla_sweep` is `Player.isSweepAttack` (a charged, grounded, not critical sword hit below the speed limit); `sweeping` starts as it and may force or stop the sweep; `canceled` skips the later mods and keeps `sweeping` as it is (a mod doing its own sweep cancels with `sweeping` false). A critical hit that sweeps has both sounds. Fires on the Game that runs the attack, and on the attacking client, which only asks.
 */
public final class SweepAttack {
    public static final String ID = "sweep_attack";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:SweepAttackEvent";

    private SweepAttack() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
