package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * On the authoritative server, the block at `pos` is being replaced. `state` is its outgoing state. Read the retiring block entity through `entity`; its attachments are still available through the level host. Use `effects` to suppress the base container scatter, scatter additional slots, spawn positioned item entities or award experience. For item spawns, `motion: Option<[f64; 3]>` selects random (`None`) or explicit (`Some`) velocity. A non-finite motion returns `NonFiniteMotion` without affecting other calls. The game scatters base contents first unless suppressed, then applies contributed slots, positioned items and experience in that order. Calls within each group keep their order. An empty slot takes the position draws of `Containers.dropItemStack` without spawning anything. Nothing from a panicking Part is applied. The level host permits reads and random draws, not arbitrary writes; its `dimension()` names the dimension the block is removed in. Update flag 256 skips the call.
 */
@SideAnnotation(Side.SERVER)
public interface PreRemoveSideEffects {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void preRemoveSideEffects(java.lang.Object pos, java.lang.Object state, java.lang.Object entity, java.lang.Object effects, CallbackInfo ci);
}