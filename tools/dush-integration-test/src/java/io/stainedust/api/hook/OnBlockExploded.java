package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * An explosion destroys this block, before removal and while its live block entity is readable. Writes are allowed; the engine still replaces the cell with air afterwards, including a replacement written by the part.
 */
@SideAnnotation(Side.SERVER)
public interface OnBlockExploded {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void onBlockExploded(java.lang.Object pos, java.lang.Object state, java.util.Optional<java.lang.Object> blockentity, java.lang.Object explosion, CallbackInfo ci);
}