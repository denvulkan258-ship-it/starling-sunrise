package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `PlayerInteractEvent.RightClickItem`, immediately before `Item.use`. Cancel skips its Part and vanilla behaviour; its result defaults to `Pass`. `Success`, `SuccessServer` and `Consume` end the client's hand loop. `Success` swings on the client, `SuccessServer` on the server, and `Consume` has no swing. A client without this mod predicts vanilla here; the server corrects it.
 */
@SideAnnotation(Side.BOTH)
public interface RightClickItem {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void rightClickItem(java.lang.Object click, java.lang.Object cancellationresult, java.lang.Boolean canceled, CallbackInfo ci);
}