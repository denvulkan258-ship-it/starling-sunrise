package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The optional classification of `event.state` at `event.pos` (`IBlockExtension.getBlockPathType`). Asked before every vanilla rule, including air and `is_pathfindable`. `Some` replaces the whole static classification; `None` declines to vanilla. The read-only level host is the level that owns `pos`, so the same state may answer differently at different positions. No mob is supplied: engine callers in NeoForge pass null. The server's 4096-slot positional cache stores the final static classification, including Open, until a matching block-updated notification or slot collision. It survives time, reload and chunk lifetime. Ordinary writes clear only on actual change with UPDATE_CLIENTS and full status at least BLOCK_TICKING; direct block-entity notifications clear even unchanged state. Neighbour and mob-specific adjustments run afterwards, outside that cache. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.SERVER)
public interface BlockPathType {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void blockPathType(java.lang.Object pos, java.lang.Object state, java.util.Optional<java.lang.Object> pathtype, CallbackInfo ci);
}