package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register client tooltip component factories for custom `TooltipComponentData` types (NeoForge's `RegisterClientTooltipComponentFactoriesEvent`). Asked once at client startup. Call `event.factories.register::<MyData, MyClientComponent>(|data| ...)` to map each custom `TooltipComponent` produced by `ItemPart::tooltip_image` or `render_tooltip_gather_components` into a `ClientTooltipComponent` that measures and draws itself. A later registration for the same type replaces the earlier one. A listener that panics leaves all previously registered factories in place and publishes none of its own.
 */
public final class RegisterClientTooltipComponentFactories {
    public static final String ID = "register_client_tooltip_component_factories";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterClientTooltipComponentFactoriesEvent";

    private RegisterClientTooltipComponentFactories() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
