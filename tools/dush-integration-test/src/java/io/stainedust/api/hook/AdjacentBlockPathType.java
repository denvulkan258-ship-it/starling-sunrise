package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The optional contribution of the neighbour `event.state` at `event.pos` (`IBlockExtension.getAdjacentBlockPathType`). `event.path_type` is that neighbour's own classified type, not the node's type. The readonly host reads the owning level. `Some` immediately becomes the node's type and ends the scan, even if equal to its current type; `None` keeps that neighbour's fluid and vanilla fallback, never suppressing it. Vanilla water contributes through its classified path type: a solid waterlogged block remains `Blocked`. Custom fluids default to `WaterBorder`. Neighbours are visited x, then y, then z, each from -1 to 1, excluding the node's own column. No mob is supplied. These answers run after static classification; per-search evaluator caches remain. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.SERVER)
public interface AdjacentBlockPathType {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void adjacentBlockPathType(java.lang.Object pos, java.lang.Object state, java.lang.Object pathtype, java.util.Optional<java.lang.Object> adjacent, CallbackInfo ci);
}