package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register modifiers that attach typed data to [`EntityRenderState`] right after vanilla extraction, before host-less submission (`EntityRenderer::submit` and `EntityRenderLayer::submit`), matching NeoForge's `RegisterRenderStateModifiersEvent`. Asked once at client startup before the first resource load; each resource load resolves registered targets against the loaded entity types. Targets reuse [`LayerTarget`] (`LayerTarget::Entity(id)` or `LayerTarget::Player(model)`). Modifiers run once per entity draw in registration order with a read-only `&dyn ClientHost` and an optional live `EntityRef` (`None` for synthetic previews); both replacement renderers and entity layers read that same extracted state. No live entity borrow is kept across frames. A panicking modifier has its edits discarded and is disabled for the session with an error log and toast naming the mod, without affecting other modifiers. Native-only (not on wasm).
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterRenderStateModifiers {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerRenderStateModifiers(java.lang.Object modifiers, CallbackInfo ci);
}