package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Render-only world-space camera position after `Camera.alignWithEntity` places the camera (`Camera.setPosition`). Starts from the frame's placed world position in blocks: after vanilla entity alignment (including an interpolating minecart rider). Read the previous listener's accepted position with `position.coordinates()`. Pin individual axes with `position.set([Some(x), None, None])`; a non-finite edit returns `false` and leaves the last accepted position intact. The render camera and its audio listener move; the player's position, eye and aim do not. A perspective request during this callback re-aligns an entity-bound camera, keeping only the explicitly pinned coordinates, even if unchanged. It does not reposition a custom camera.
 */
@SideAnnotation(Side.CLIENT)
public interface CameraPosition {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void cameraPosition(java.lang.Float partial, java.lang.Object position, CallbackInfo ci);
}