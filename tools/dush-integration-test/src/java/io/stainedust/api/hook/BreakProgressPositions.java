package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * When a crack is set or changes stage, supply additional positions drawn at that same stage. Only parts on the cracked `state` are called, for both the local player's predicted crack and other players' cracks. `positions` starts empty; the original `pos` is always drawn separately. Answers are stored with the crack, not requested during rendering, and disappear when the crack clears, expires or its client level closes. Display bounds: at most 64 distinct extras, anywhere in the supplied `level`. The origin and duplicates are dropped, and so is every extra past the 64th; they produce a debug log, never a panic. The crack over a position's block model is drawn only within vanilla's 32-block camera distance (`LevelExtractor.extractBlockDestroyAnimation`), so an extra far from the camera costs nothing there; a block entity's own draws read the stage through `BlockEntityDrawContext::crumbling_stage`, as vanilla's block-entity overlay does, with no distance filter of its own. These limits constrain only the display, not block interaction. This hook changes neither break speed nor what breaks.
 */
@SideAnnotation(Side.CLIENT)
public interface BreakProgressPositions {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void breakProgressPositions(java.lang.Object level, java.lang.Object pos, java.lang.Object state, java.lang.Byte progress, java.util.List<java.lang.Object> positions, CallbackInfo ci);
}