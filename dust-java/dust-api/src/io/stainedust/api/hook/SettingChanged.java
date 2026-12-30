package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A registered setting changed through a typed write, Options > Mods, or a settings reload. Runs on the side that changed the value, after publishing it. Only the setting's owner hears it. `value` is the new value. The listener gets a read-only [`Host`](crate::Host): the write that caused the notice is already committed, and a listener that wrote its own key from here would notify itself without end. Make a follow-up write from the callback that made the first one.
 */
public final class SettingChanged {
    public static final String ID = "setting_changed";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:SettingChangedEvent";

    private SettingChanged() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
