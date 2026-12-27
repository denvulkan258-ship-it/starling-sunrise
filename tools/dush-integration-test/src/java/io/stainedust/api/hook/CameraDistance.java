package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Final scaled third-person camera distance, before visual-shape collision clipping. `entity` includes its living scale/distance and optional mount scale/distance. Only finite requests in 0..=1024 blocks replace the vanilla distance.
 */
@SideAnnotation(Side.CLIENT)
public interface CameraDistance {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void cameraDistance(java.lang.Float partial, java.lang.Boolean mirrored, java.lang.Object entity, java.lang.Float distance, CallbackInfo ci);
}