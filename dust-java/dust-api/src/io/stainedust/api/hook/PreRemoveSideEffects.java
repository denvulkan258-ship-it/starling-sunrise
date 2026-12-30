package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * On the authoritative server, the block at `pos` is being replaced. `state` is its outgoing state. Read the retiring block entity through `entity`; its attachments are still available through the level host. Use `effects` to suppress the base container scatter, scatter additional slots, spawn positioned item entities or award experience. For item spawns, `motion: Option<[f64; 3]>` selects random (`None`) or explicit (`Some`) velocity. A non-finite motion returns `NonFiniteMotion` without affecting other calls. The game scatters base contents first unless suppressed, then applies contributed slots, positioned items and experience in that order. Calls within each group keep their order. An empty slot takes the position draws of `Containers.dropItemStack` without spawning anything. Nothing from a panicking Part is applied. The level host permits reads and random draws, not arbitrary writes; its `dimension()` names the dimension the block is removed in. Update flag 256 skips the call.
 */
public final class PreRemoveSideEffects {
    public static final String ID = "pre_remove_side_effects";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 6;
    public static final String OWNER_TRAIT = "BlockEntityPart";
    public static final String EVENT = "event:PreRemoveSideEffectsEvent";

    private PreRemoveSideEffects() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
