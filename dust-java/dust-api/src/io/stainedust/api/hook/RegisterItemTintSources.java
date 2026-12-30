package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register the item tint sources a mod adds (NeoForge's `RegisterColorHandlersEvent.ItemTintSources`). Asked once at start on the client, before resources load. Use [`RegisterItemTintSourcesEvent::register`] to bind each tint source identifier directly to its decode-time factory, which parses the tint entry's JSON object once on each load/reload and returns the per-stack ARGB colour callback. Any valid `<namespace>:<path>` identifier (including `minecraft:`) is accepted; a later registration for the same id replaces the earlier one (last-writer-wins), and registering a built-in vanilla tint source id overrides that built-in when decoding item definitions.
 */
public final class RegisterItemTintSources {
    public static final String ID = "register_item_tint_sources";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterItemTintSourcesEvent";

    private RegisterItemTintSources() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
