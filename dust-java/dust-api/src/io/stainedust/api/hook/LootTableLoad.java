package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A native mod's hook point (docs/modding/src/how-to/native-mods.md), declared in `hooks/ *.rs` with the game's: the loot table `id` (`minecraft:chests/simple_dungeon`, `minecraft:blocks/stone`, `minecraft:entities/zombie`) as it loads, its JSON after the data packs', before anything rolls it (NeoForge's `LootTableLoadEvent`, Fabric's `LootTableEvents.MODIFY`). Add pools to `table["pools"]` or entries to a pool's `entries`, change or replace it (no pools: it drops nothing; keep its `random_sequence` when replacing it, as a mob's table without one drops nothing). Called once per table in id order when the server loads or reloads its data, with the `DataLoadContext` of that owning load (`origin()` is always `ServerDataLoad`: the client never loads loot tables, so the hook never fires there).
 */
public final class LootTableLoad {
    public static final String ID = "loot_table_load";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:LootTableLoadEvent";

    private LootTableLoad() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
