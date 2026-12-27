package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A trunk placer is about to place the block under its trunk at `pos`, where the soil `state` this part is attached to stands (`IBlockExtension.onTreeGrow`, asked from `TrunkPlacer.placeBelowTrunkBlock`). Answer `Some(Some(state))` to place `state` there through the tree's trunk setter, `Some(None)` to place nothing, or `None` to leave it to the tree's `below_trunk_provider` (vanilla's trees place dirt unless the soil is in `#minecraft:cannot_replace_below_tree_trunk`). A part that answers skips the provider and its draws. Asked once per trunk, four times for the 2×2 trunks (giant, mega jungle, dark oak). Draw only from `event.random`, the tree's own: your draws fall between the tree's, in call order. Server-side, on the worldgen worker threads and on the server thread when a sapling grows, with the server's worldgen `context`: no `Host`, no writes. NeoForge's `feature` argument is left out: an inline tree feature has no key. Diverges from upstream: new hook. A disabled owner's subscribed Part keeps the soil unchanged; the rest of the tree still grows.
 */
@SideAnnotation(Side.SERVER)
public interface OnTreeGrow {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void onTreeGrow(java.lang.Object state, java.lang.Object pos, java.lang.Object random, java.util.Optional<java.util.Optional<java.lang.Object>> soil, CallbackInfo ci);
}