package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Before an explicit server-wide weather parameter write by `/weather`, a mod or a GameTest weather environment. GameTest saves its level's actual weather type and proposes it again on teardown. `dimension` is the origin of the write, not its scope. `clear_ticks` is the requested clear timer and `weather_ticks` sets both the rain and thunder timers. These timers and the `raining` and `thundering` flags are read-only proposals: editing your event copy changes neither the write nor what other listeners see. Natural weather ticks and direct strength changes do not fire this hook. Return `Flow::Cancel` or set `event.cancelled` to skip the proposed write. A veto is accepted only on normal return and is logged with the mod's ID. A final veto makes `LevelRef::set_weather` return `false`. A panic is logged with the mod's ID and shown in an error toast; it disables only that mod's weather callback for the session. Phase and reentry refusals are logged each time without disabling the callback. A nested setter skips callbacks for this hook already running on the thread; other eligible listeners still run. A veto or failure does not undo Host writes.
 */
@SideAnnotation(Side.SERVER)
public interface WeatherChange {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void weatherChange(java.lang.String dimension, java.lang.Integer clearticks, java.lang.Integer weatherticks, java.lang.Boolean raining, java.lang.Boolean thundering, java.lang.Boolean cancel, CallbackInfo ci);
}