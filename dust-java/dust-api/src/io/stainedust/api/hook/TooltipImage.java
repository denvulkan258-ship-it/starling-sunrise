package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Optional tooltip component data for this item stack (`Item.getTooltipImage`). Answer `Some(TooltipComponent::custom(data))` (or `Some(TooltipComponent::bundle(stack))`) to insert a component after the item's name line before `render_tooltip_gather_components` runs. Register a client factory for custom data types in `register_client_tooltip_component_factories`. Answer `None` to leave the vanilla tooltip component unchanged. A callback or retained payload destructor panic disables only this item-part registration for this hook. Client-side.
 */
public final class TooltipImage {
    public static final String ID = "tooltip_image";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:TooltipImageEvent";

    private TooltipImage() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
