package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Observe an operator-visible log line on a dedicated or integrated server. `level` is `INFO`, `WARN` or `ERROR`, `thread` names the logging thread, and `message` is the text without its timestamp, thread or level prefix. Lines from every logging thread are delivered in order on the server thread at the start of the next server tick. The tap starts on the first tick with an enabled listener; without one, no log is captured and no queue is allocated or locked in the idle path. A listener's own log calls are not tapped. The queue keeps the oldest 4096 lines and discards later ones until it drains. `dropped` reports the number discarded on the first line of that batch and is zero on all other lines. `message` keeps its first 8192 bytes and `thread` its first 128, at a character boundary. A listener cannot change or suppress the log.
 */
@SideAnnotation(Side.SERVER)
public interface ConsoleLine {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void consoleLine(java.lang.String level, java.lang.String thread, java.lang.String message, java.lang.Long dropped, CallbackInfo ci);
}