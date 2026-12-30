package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player is tuning a note block on the authoritative server, not in client prediction. `context` gives its dimension, position, instrument and old note; `new_note` starts as vanilla's cycled note. Set it to 0 through 24; an out-of-range value keeps vanilla's. Cancel to leave the note unchanged and prevent playback.
 */
public final class NoteBlockChange {
    public static final String ID = "note_block_change";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:NoteBlockChangeEvent";

    private NoteBlockChange() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
