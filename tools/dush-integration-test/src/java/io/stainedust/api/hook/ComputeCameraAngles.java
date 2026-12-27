package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Client camera angles before `Camera.setRotation`, third-person mirroring, detached back-off, and sleeping bed rotation (`ViewportEvent.ComputeCameraAngles` in `Camera.alignWithEntity`). Starts from the camera entity's interpolated `(view_y_rot(partial), view_x_rot(partial), 0.0)` in degrees. Each listener sees the preceding listener's assignments, with no filtering or normalization at dispatch, as in NeoForge's setters. This hook does not run for the interpolating `NewMinecartBehavior` rider branch. Third-person front mirroring (`yaw + 180`, `-pitch`, `-roll`), detached back-off along the rotated look vector, and sleeping bed rotation run after this hook, matching NeoForge. `ClientHost::set_camera_type` called before or during this hook takes effect before that detached placement runs. The effective camera angles orient the picture and audio listener; the entity's eye rotation, the player's aim and the separate view transform do not change.
 */
@SideAnnotation(Side.CLIENT)
public interface ComputeCameraAngles {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void computeCameraAngles(java.lang.Float partial, java.lang.Float yaw, java.lang.Float pitch, java.lang.Float roll, CallbackInfo ci);
}