package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `CriticalHitEvent`: a player's melee hit on a living `target_kind` (`minecraft:zombie`, `minecraft:armor_stand`) that deals damage, where `Player.attack` decides whether it is critical. `vanilla_critical` is vanilla's answer; `critical` starts as it and may be forced or denied (as in vanilla a critical hit prevents the sweep, so a forced crit loses it; a denied crit loses the crit sound and particles); `damage_multiplier` starts at 1.5 for vanilla's critical and 1.0 otherwise, and scales the damage only while `critical` ends true. Not fired for a target that is no living entity (a dragon part) or when the hit does no damage. Fires on the Game that runs the attack, and on the attacking client, which only asks: once for each melee attack the local player sends on a living entity, with `vanilla_critical` from what the client knows; what a listener writes there changes no packet, no server decision and nothing drawn.
 */
public final class CriticalHit {
    public static final String ID = "critical_hit";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:CriticalHitEvent";

    private CriticalHit() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
