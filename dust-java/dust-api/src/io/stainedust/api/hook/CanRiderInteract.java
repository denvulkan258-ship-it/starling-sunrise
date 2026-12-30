package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Whether this candidate counts normally in the client's ordinary entity pick despite sharing the camera's root vehicle. Mirrors NeoForge's `IEntityExtension.canRiderInteract`, false by default. Only parts attached to the candidate's type are asked, in dependency order; `allowed` starts false and the last write wins. `event.subject` is an [`EntityClientScope`](mod_api::EntityClientScope): `with_view` lends a read-only [`EntityClientView`](mod_api::EntityClientView) of the candidate (handle, kind, position, rotation, UUID), and `host()` borrows `&mut dyn ClientHost` sequentially. Asked only at the same-vehicle branch of `ProjectileUtil.getEntityHitResult`, after a non-inside ray intersection qualifies against the running nearest distance. True lets this candidate update that distance normally. Inside-box selection does not ask it. Both the tick and frame pick use this rule. Attack-range component rays have no same-vehicle restriction and do not ask it. No server reach or interaction checks change.
 */
public final class CanRiderInteract {
    public static final String ID = "can_rider_interact";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "EntityPart";
    public static final String EVENT = "event:CanRiderInteractEvent";

    private CanRiderInteract() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
