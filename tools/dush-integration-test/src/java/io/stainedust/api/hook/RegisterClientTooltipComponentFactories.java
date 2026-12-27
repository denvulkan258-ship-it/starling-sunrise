package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register client tooltip component factories for custom `TooltipComponentData` types (NeoForge's `RegisterClientTooltipComponentFactoriesEvent`). Asked once at client startup. Call `event.factories.register::<MyData, MyClientComponent>(|data| ...)` to map each custom `TooltipComponent` produced by `ItemPart::tooltip_image` or `render_tooltip_gather_components` into a `ClientTooltipComponent` that measures and draws itself. A later registration for the same type replaces the earlier one. A listener that panics leaves all previously registered factories in place and publishes none of its own.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterClientTooltipComponentFactories {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerClientTooltipComponentFactories(java.lang.Object factories, CallbackInfo ci);
}