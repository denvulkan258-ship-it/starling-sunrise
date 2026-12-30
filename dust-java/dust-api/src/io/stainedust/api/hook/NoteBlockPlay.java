package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The note block at `pos` is about to play (NeoForge's `NoteBlockEvent.Play`, in `NoteBlock.playNote`), once a block above no longer mutes it. `player` and `player_entity_id` name the player who tuned or punched it, and are `None` for redstone. `instrument` is its instrument and `note` its note, 0 to 24; change either to play another (a note out of range keeps the block's own). Set `cancel` and it doesn't play: no sound, no particle, no `note_block_play` game event. Server-side.
 */
public final class NoteBlockPlay {
    public static final String ID = "note_block_play";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:NoteBlockPlayEvent";

    private NoteBlockPlay() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
