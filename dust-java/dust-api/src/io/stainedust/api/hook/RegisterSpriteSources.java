package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register the atlas sprite source types a mod adds (NeoForge's `RegisterSpriteSourcesEvent`). Asked once at start on the client, before resources load. Use [`RegisterSpriteSourcesEvent::register`] to bind each type identifier directly to its provider callback; an entry of an atlas definition's `sources` whose `type` is a registered id invokes that provider at its place in the list, on every load and reload. Any valid `<namespace>:<path>` identifier (including `minecraft:`) is accepted; a later registration for the same id replaces the earlier one, and registering a built-in vanilla source id overrides that built-in when decoding atlas definitions.
 */
public final class RegisterSpriteSources {
    public static final String ID = "register_sprite_sources";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterSpriteSourcesEvent";

    private RegisterSpriteSources() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
