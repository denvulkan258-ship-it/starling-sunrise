package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Whether this candidate counts normally in the client's ordinary entity pick despite sharing the camera's root vehicle. Mirrors NeoForge's `IEntityExtension.canRiderInteract`, false by default. Only parts attached to the candidate's type are asked, in dependency order; `allowed` starts false and the last write wins. `event.subject` is an [`EntityClientScope`](mod_api::EntityClientScope): `with_view` lends a read-only [`EntityClientView`](mod_api::EntityClientView) of the candidate (handle, kind, position, rotation, UUID), and `host()` borrows `&mut dyn ClientHost` sequentially. Asked only at the same-vehicle branch of `ProjectileUtil.getEntityHitResult`, after a non-inside ray intersection qualifies against the running nearest distance. True lets this candidate update that distance normally. Inside-box selection does not ask it. Both the tick and frame pick use this rule. Attack-range component rays have no same-vehicle restriction and do not ask it. No server reach or interaction checks change.
 */
@SideAnnotation(Side.CLIENT)
public interface CanRiderInteract {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void canRiderInteract(java.lang.Object subject, java.lang.Boolean allowed, CallbackInfo ci);
}