package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `chunk`'s ticket level went from `old` to `new` (NeoForge's `ChunkTicketLevelUpdatedEvent`, from `ChunkMap.updateChunkScheduling`): a player, a forced chunk, a portal or the dragon fight's arena began or ceased to keep it alive or ticking. It is the level of the chunk's loading tickets (`DistanceManager`'s chunk tracker), not the simulation distance's. A level is a `ChunkTicketLevel`: the number `ChunkLevel` gives, 31 and lower entity ticking, 32 block ticking and 33 loaded without ticking, or `Unloaded`; none is clamped to the ticking range. Never told with `old == new`. Told in order, once for each time a chunk's level changed: a chunk that changes twice in a tick is told twice, the second `old` the first `new`. Within one update of the level's tickets the chunks come by position (x, then z), which is not vanilla's order. A new level's tickets tell every chunk they keep loaded as coming from `Unloaded`. Told once a tick, in the server's tick of the level, after the tickets were updated for every player there; a level with no player in it is not ticked and tells nothing until it is. NeoForge's `chunkHolder` is not given: Sunrise keeps no chunk holders. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface ChunkTicketLevelUpdated {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void chunkTicketLevelUpdated(java.lang.Object chunk, java.lang.Object old, java.lang.Object _new, CallbackInfo ci);
}