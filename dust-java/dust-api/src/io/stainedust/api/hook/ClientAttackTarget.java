package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Before a client's ordinary melee click attacks entities (not a spear jab), after the interaction-key cancellation hook. `targets` starts with the crosshair entity, if any. Replace, clear or append targets for redirected or multi-target hits. There is no batch cap. Duplicates are sent once, in first-occurrence order. The committed crosshair entry keeps its tick-pick point and client occlusion policy; the tick's selection is not re-hit. Additional targets are rechecked for the current client epoch, attackability, reach, held-item range and occlusion. Clearing an entity hit does not mine the block behind it; an untouched empty list keeps vanilla's block/miss path. Server checks and cooldowns still apply to every attack. Returning `Flow::Cancel` cancels the whole batch. NeoForge's `AttackEntityEvent` is the corresponding attack notice; this hook is client-side only.
 */
public final class ClientAttackTarget {
    public static final String ID = "client_attack_target";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ClientAttackTargetEvent";

    private ClientAttackTarget() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
