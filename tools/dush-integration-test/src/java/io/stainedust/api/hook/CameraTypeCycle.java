package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `key.togglePerspective` (F5) is cycling the window's camera type (`Minecraft.handleKeybinds` calling `Options.setCameraType(getCameraType().cycle())`): `previous` is the type it leaves, and `next` comes in as vanilla's next one (first person, third person behind, third person in front, then first person again); set `next` to another, to skip a type or keep one. Once a press, before the type changes; the post effect of the camera entity follows the answer as it follows vanilla's. `camera_type` and `set_camera_type` read and set the type at any other moment. Client-side. Beyond NeoForge: there is no counterpart. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.CLIENT)
public interface CameraTypeCycle {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void cameraTypeCycle(java.lang.Object previous, java.lang.Object next, CallbackInfo ci);
}