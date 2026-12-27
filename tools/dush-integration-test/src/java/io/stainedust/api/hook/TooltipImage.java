package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Optional tooltip component data for this item stack (`Item.getTooltipImage`). Answer `Some(TooltipComponent::custom(data))` (or `Some(TooltipComponent::bundle(stack))`) to insert a component after the item's name line before `render_tooltip_gather_components` runs. Register a client factory for custom data types in `register_client_tooltip_component_factories`. Answer `None` to leave the vanilla tooltip component unchanged. A callback or retained payload destructor panic disables only this item-part registration for this hook. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface TooltipImage {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void tooltipImage(java.lang.Object stack, java.util.Optional<java.lang.Object> component, CallbackInfo ci);
}