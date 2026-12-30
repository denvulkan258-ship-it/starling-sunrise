package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `ModifyCustomSpawnersEvent`: the server `level` builds its custom spawner list once when it opens. `spawners` is an editor over that ordered list, which starts with vanilla's five built-ins (`WanderingTrader`, `Patrol`, `Cat`, `VillageSiege` and `Phantom`, in the order Sunrise ticks them) for the Overworld, and starts empty for other dimensions (matching vanilla `MinecraftServer#createLevels`). Inspect every entry, built-in or a mod's, with `get`, `entries` and `position`; `insert` an owned `CustomSpawner` at any place (0 puts it before the built-ins) or `add` it at the end, `remove` a built-in kind, `remove_at` any entry and `move_entry` any entry. The level owns an added instance for its lifetime, ticking it directly once per eligible server tick (outside debug worlds, with `spawn_mobs` enabled, matching `ServerChunkCache#tickChunks`) inside a server transaction and dropping it when the level unloads or the world closes. Every entry in the list runs in one ordered walk (`ServerLevel#tickCustomSpawners`); a removed built-in never ticks, so its random draws are gone with it. The editor does not own the live list: a listener's edits are staged and applied after every listener ran, and a listener that panics has its edits undone, so an instance it removed stays in the level with its state. With no listener, or one that leaves the list alone, the level ticks exactly vanilla's spawners. Server-side, not cancellable.
 */
public final class ModifyCustomSpawners {
    public static final String ID = "modify_custom_spawners";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ModifyCustomSpawnersEvent";

    private ModifyCustomSpawners() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
