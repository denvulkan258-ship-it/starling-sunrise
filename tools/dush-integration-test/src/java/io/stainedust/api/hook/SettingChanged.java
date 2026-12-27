package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A registered setting changed through a typed write, Options > Mods, or a settings reload. Runs on the side that changed the value, after publishing it. Only the setting's owner hears it. `value` is the new value. The listener gets a read-only [`Host`](crate::Host): the write that caused the notice is already committed, and a listener that wrote its own key from here would notify itself without end. Make a follow-up write from the callback that made the first one.
 */
@SideAnnotation(Side.BOTH)
public interface SettingChanged {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void settingChanged(java.lang.String modid, java.lang.String key, java.lang.Object value, CallbackInfo ci);
}