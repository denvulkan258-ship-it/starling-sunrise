package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The data maps of a registry were reloaded on the server or synced to the client (NeoForge's `DataMapsUpdatedEvent`): the place to build caches from the new values or post-process them. `registry` is the registry's id (`minecraft:item`, `minecraft:block`) and `cause` says how they arrived. A listener cannot cancel or change anything. `ServerReload`: the server merged the values of the data maps registered during startup (`Registrar::register_data_map` / `Registrar::register_data_map_by_name`) from the world's data packs and mods' files. Fires once for each registry that has a map, right after `tags_updated`'s `ServerDataLoad` (tags are bound), on a world's first open and after every `/reload`. `context.data_map(...)`, `context.data_map_value(...)` and `context.data_map_entries(...)` read the new values. `ClientSync`: the client received and installed a synced data-map snapshot for `registry` from the server (on initial join and after every server `/reload`). `context.data_map(...)`, `context.data_map_value(...)` and `context.data_map_entries(...)` read the newly synced values. Receives a [`ReloadContext`] for published data queries; world handles and transactions are not present on this context.
 */
@SideAnnotation(Side.BOTH)
public interface DataMapsUpdated {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void dataMapsUpdated(java.lang.String registry, java.lang.Object cause, CallbackInfo ci);
}