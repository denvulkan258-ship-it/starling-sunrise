package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The mob's mod brain behaviors, joined into the species' brain beside vanilla's (#824): built wherever the brain is built — its first tick and every rebuild — started and stopped in `Brain.tick`'s order, fresh state each build, nothing saved. Branch on the mob with `event.behaviors.mob()`. Staged where the brain is constructed or rebuilt (or at construction for species with no brain, where adds refuse with [`BehaviorRefusal::NoBrain`]) and dispatched with a scoped server host at the owning server boundary; the listener's transactional writes and the staged behaviors apply to the original brain together, refusing without recomputing if the mob or its brain changed while listeners ran. Server-side.
 */
public final class RegisterBehaviors {
    public static final String ID = "register_behaviors";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "EntityPart";
    public static final String EVENT = "";

    private RegisterBehaviors() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
