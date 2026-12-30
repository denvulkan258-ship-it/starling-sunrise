package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The data maps of a registry were reloaded on the server or synced to the client (NeoForge's `DataMapsUpdatedEvent`): the place to build caches from the new values or post-process them. `registry` is the registry's id (`minecraft:item`, `minecraft:block`) and `cause` says how they arrived. A listener cannot cancel or change anything. `ServerReload`: the server merged the values of the data maps registered during startup (`Registrar::register_data_map` / `Registrar::register_data_map_by_name`) from the world's data packs and mods' files. Fires once for each registry that has a map, right after `tags_updated`'s `ServerDataLoad` (tags are bound), on a world's first open and after every `/reload`. `context.data_map(...)`, `context.data_map_value(...)` and `context.data_map_entries(...)` read the new values. `ClientSync`: the client received and installed a synced data-map snapshot for `registry` from the server (on initial join and after every server `/reload`). `context.data_map(...)`, `context.data_map_value(...)` and `context.data_map_entries(...)` read the newly synced values. Receives a [`ReloadContext`] for published data queries; world handles and transactions are not present on this context.
 */
public final class DataMapsUpdated {
    public static final String ID = "data_maps_updated";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:DataMapsUpdatedEvent";

    private DataMapsUpdated() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
