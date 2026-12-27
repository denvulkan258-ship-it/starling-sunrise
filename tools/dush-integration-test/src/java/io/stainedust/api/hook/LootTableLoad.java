package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A native mod's hook point (docs/modding/src/how-to/native-mods.md), declared in `hooks*_/.rs` with the game's: the loot table `id` (`minecraft:chests/simple_dungeon`, `minecraft:blocks/stone`, `minecraft:entities/zombie`) as it loads, its JSON after the data packs', before anything rolls it (NeoForge's `LootTableLoadEvent`, Fabric's `LootTableEvents.MODIFY`). Add pools to `table["pools"]` or entries to a pool's `entries`, change or replace it (no pools: it drops nothing; keep its `random_sequence` when replacing it, as a mob's table without one drops nothing). Called once per table in id order when the server loads or reloads its data, with the `DataLoadContext` of that owning load (`origin()` is always `ServerDataLoad`: the client never loads loot tables, so the hook never fires there).
 */
@SideAnnotation(Side.SERVER)
public interface LootTableLoad {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void lootTableLoad(java.lang.String id, java.lang.Object table, CallbackInfo ci);
}