package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Client camera angles before `Camera.setRotation`, third-person mirroring, detached back-off, and sleeping bed rotation (`ViewportEvent.ComputeCameraAngles` in `Camera.alignWithEntity`). Starts from the camera entity's interpolated `(view_y_rot(partial), view_x_rot(partial), 0.0)` in degrees. Each listener sees the preceding listener's assignments, with no filtering or normalization at dispatch, as in NeoForge's setters. This hook does not run for the interpolating `NewMinecartBehavior` rider branch. Third-person front mirroring (`yaw + 180`, `-pitch`, `-roll`), detached back-off along the rotated look vector, and sleeping bed rotation run after this hook, matching NeoForge. `ClientHost::set_camera_type` called before or during this hook takes effect before that detached placement runs. The effective camera angles orient the picture and audio listener; the entity's eye rotation, the player's aim and the separate view transform do not change.
 */
public final class ComputeCameraAngles {
    public static final String ID = "compute_camera_angles";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ComputeCameraAngles() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
