package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `BlockItem.updatePlacementContext`: replace `context` before selecting the block's placement state, on both sides with a read-only level host. `Some(Some(context))` rewrites the target and click, `Some(None)` refuses placement, and `None` keeps the item's vanilla rewrite (including scaffolding's column walk). The placing item cannot be changed. The actual pre-use `stack` supplies the item key and components. `context.source` distinguishes a player placement (`PlacementSource::Player { yaw, pitch, sneaking, rotation }`) from a directional non-player placement (`PlacementSource::Directional { direction }`): the effective placement rules, which a rewrite can change independently of `placer`. `rotation` overrides `getRotation` alone, for a fake player whose placement rotation differs from its yaw (`PlaneDirectionalPlaceContext.getRotation`); the horizontal and nearest-looking directions still come from `yaw` and `pitch`. `placer` supplies the actual player's handle and eyes on this side, or is absent for a dispenser. A player's original destination may be occupied: a part can redirect the placement even when vanilla would refuse it there. A dispenser still needs a replaceable front cell before asking the part. With no answer, vanilla checks the original destination before its own rewrite. A part's rewritten destination must be loaded, in bounds, and replaceable with the supplied context. Non-finite click or player view values, or a non-finite `rotation` override, are refused. A rewritten directional context's `replace_clicked` is read from the block at `hit_pos`, not from the answer, and a directional question vanilla throws on (`PlacementStateError::NoVerticalLook` or `ReplacingClickedCycle`) refuses the placement. Survival and obstruction still apply at the final position.
 */
public final class PlacementContext {
    public static final String ID = "placement_context";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 4;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:PlacementContextEvent";

    private PlacementContext() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
