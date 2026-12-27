package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register the atlas sprite source types a mod adds (NeoForge's `RegisterSpriteSourcesEvent`). Asked once at start on the client, before resources load. Use [`RegisterSpriteSourcesEvent::register`] to bind each type identifier directly to its provider callback; an entry of an atlas definition's `sources` whose `type` is a registered id invokes that provider at its place in the list, on every load and reload. Any valid `<namespace>:<path>` identifier (including `minecraft:`) is accepted; a later registration for the same id replaces the earlier one, and registering a built-in vanilla source id overrides that built-in when decoding atlas definitions.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterSpriteSources {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerSpriteSources(java.util.List<java.lang.Object> sources, CallbackInfo ci);
}