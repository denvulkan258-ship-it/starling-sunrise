package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * NeoForge's `ModifyCustomSpawnersEvent`: the server `level` builds its custom spawner list once when it opens. `spawners` is an editor over that ordered list, which starts with vanilla's five built-ins (`WanderingTrader`, `Patrol`, `Cat`, `VillageSiege` and `Phantom`, in the order Sunrise ticks them) for the Overworld, and starts empty for other dimensions (matching vanilla `MinecraftServer#createLevels`). Inspect every entry, built-in or a mod's, with `get`, `entries` and `position`; `insert` an owned `CustomSpawner` at any place (0 puts it before the built-ins) or `add` it at the end, `remove` a built-in kind, `remove_at` any entry and `move_entry` any entry. The level owns an added instance for its lifetime, ticking it directly once per eligible server tick (outside debug worlds, with `spawn_mobs` enabled, matching `ServerChunkCache#tickChunks`) inside a server transaction and dropping it when the level unloads or the world closes. Every entry in the list runs in one ordered walk (`ServerLevel#tickCustomSpawners`); a removed built-in never ticks, so its random draws are gone with it. The editor does not own the live list: a listener's edits are staged and applied after every listener ran, and a listener that panics has its edits undone, so an instance it removed stays in the level with its state. With no listener, or one that leaves the list alone, the level ticks exactly vanilla's spawners. Server-side, not cancellable.
 */
@SideAnnotation(Side.SERVER)
public interface ModifyCustomSpawners {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void modifyCustomSpawners(java.lang.Object level, java.lang.Object spawners, CallbackInfo ci);
}