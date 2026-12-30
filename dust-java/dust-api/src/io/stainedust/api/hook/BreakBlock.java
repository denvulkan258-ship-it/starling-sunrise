package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player attempts to break the block `state` at `pos`, air included: where `ServerPlayerGameMode.destroyBlock` posts NeoForge `CommonHooks.fireBlockBreak`. `event.cancelled` starts `true` when the held item, game mode, or game-master check refuses the break; listeners registered with `#[listener(receive_cancelled)]` can observe restricted attempts, and clearing `event.cancelled` bypasses the held item check while game-mode and game-master restrictions still prevent removal. Set `canceled` (return `Flow::Cancel`) to keep the block: nothing is destroyed or dropped, and a guest sees it back. Set `exp_to_drop` to `Some(amount)` to replace the experience sample later, after item drops are prepared; `None` keeps sampling. A subscribed block part's `exp_drop` answer is supplied as this event's initial amount. `block_drops` sees and may change that amount afterwards; cancellation or disabled block drops suppresses it. If a listener already removed the block or completed a nested player break at that position in that level (even if a non-air block or fluid remains), the outer break does not apply removal effects again. A break of the same block made from inside this callback does not call it again; it removes the block as a nested break. Version 3: fires for a block read from the level at the position even when it is air or its column was not resident (loaded to read it), and a nested break of the same block from the outstanding callback does not dispatch again. Server-side, for every player of the world (the helpers read the acting one). Diverges from upstream: renamed from `destroy_block`, to NeoForge's `BreakBlockEvent`.
 */
public final class BreakBlock {
    public static final String ID = "break_block";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BreakBlockEvent";

    private BreakBlock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
