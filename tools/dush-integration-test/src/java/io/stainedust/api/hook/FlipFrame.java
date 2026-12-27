package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Once for each frame presented, in a world or not, after that frame's `render_frame_post` (NeoForge's `FlipFrameEvent`): the place to rotate per-frame GPU data. Not cancellable. A frame that was not presented does not fire it. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface FlipFrame {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void flipFrame(CallbackInfo ci);
}