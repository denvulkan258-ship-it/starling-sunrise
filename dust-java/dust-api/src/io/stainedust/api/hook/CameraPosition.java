package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Render-only world-space camera position after `Camera.alignWithEntity` places the camera (`Camera.setPosition`). Starts from the frame's placed world position in blocks: after vanilla entity alignment (including an interpolating minecart rider). Read the previous listener's accepted position with `position.coordinates()`. Pin individual axes with `position.set([Some(x), None, None])`; a non-finite edit returns `false` and leaves the last accepted position intact. The render camera and its audio listener move; the player's position, eye and aim do not. A perspective request during this callback re-aligns an entity-bound camera, keeping only the explicitly pinned coordinates, even if unchanged. It does not reposition a custom camera.
 */
public final class CameraPosition {
    public static final String ID = "camera_position";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:CameraPositionEvent";

    private CameraPosition() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
