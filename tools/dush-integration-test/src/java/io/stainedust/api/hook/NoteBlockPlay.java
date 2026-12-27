package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The note block at `pos` is about to play (NeoForge's `NoteBlockEvent.Play`, in `NoteBlock.playNote`), once a block above no longer mutes it. `player` and `player_entity_id` name the player who tuned or punched it, and are `None` for redstone. `instrument` is its instrument and `note` its note, 0 to 24; change either to play another (a note out of range keeps the block's own). Set `cancel` and it doesn't play: no sound, no particle, no `note_block_play` game event. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface NoteBlockPlay {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void noteBlockPlay(java.lang.Object dimension, java.util.Optional<java.math.BigInteger> player, java.util.Optional<java.lang.Integer> playerentityid, java.lang.Object pos, java.lang.Object instrument, java.lang.Integer note, java.lang.Boolean cancel, CallbackInfo ci);
}