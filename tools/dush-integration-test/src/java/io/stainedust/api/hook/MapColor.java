package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The map colour the block `state` at `pos` in `dimension` shows on a map (`IBlockExtension.getMapColor`, which `BlockState.getMapColor` asks): set `color` to a `MapColor` id. `color` starts with the state's own colour, `StateFacts.map_color`. `MapItem.update` asks it at four places: the dirt (10) and stone (11) noise of a level with a ceiling, asked of the default states of those blocks at `BlockPos::ZERO`; every step of the scan down from the surface, where 0 (`NONE`) keeps the scan going; and the final colour of the scanned block, or of its fluid's block when the fluid is not sturdy on top. An answer above 61 is not a `MapColor` id and is refused: the game logs it once per block, keeps the colour the hook started with, and never panics. Asked on a server only, with the level read-only. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.SERVER)
public interface MapColor {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void mapColor(java.lang.Object dimension, java.lang.Object pos, java.lang.Object state, java.lang.Byte color, CallbackInfo ci);
}