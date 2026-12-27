package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player is tuning a note block on the authoritative server, not in client prediction. `context` gives its dimension, position, instrument and old note; `new_note` starts as vanilla's cycled note. Set it to 0 through 24; an out-of-range value keeps vanilla's. Cancel to leave the note unchanged and prevent playback.
 */
@SideAnnotation(Side.SERVER)
public interface NoteBlockChange {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void noteBlockChange(java.lang.Object context, java.lang.Integer newnote, java.lang.Boolean cancel, CallbackInfo ci);
}