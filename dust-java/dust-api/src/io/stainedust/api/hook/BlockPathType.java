package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The optional classification of `event.state` at `event.pos` (`IBlockExtension.getBlockPathType`). Asked before every vanilla rule, including air and `is_pathfindable`. `Some` replaces the whole static classification; `None` declines to vanilla. The read-only level host is the level that owns `pos`, so the same state may answer differently at different positions. No mob is supplied: engine callers in NeoForge pass null. The server's 4096-slot positional cache stores the final static classification, including Open, until a matching block-updated notification or slot collision. It survives time, reload and chunk lifetime. Ordinary writes clear only on actual change with UPDATE_CLIENTS and full status at least BLOCK_TICKING; direct block-entity notifications clear even unchanged state. Neighbour and mob-specific adjustments run afterwards, outside that cache. Diverges from upstream: new hook.
 */
public final class BlockPathType {
    public static final String ID = "block_path_type";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private BlockPathType() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
