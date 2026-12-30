package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The layers a mod inspects, hides or adds on living entity renderers (NeoForge's `EntityRenderersEvent.AddLayers`): `add(target, layer)`, `stock_layers(&target)` and `hide(target, stock_layer)`. Every living entity of the type, or every player of the player model, in view draws `EntityRenderLayer::submit` after its model, its unhidden stock layers and the mod layers added before, with `StockLayerDraw` to redraw a hidden stock layer per entity. The final body model is borrowed for `submit`; it is `None` when no body was posed, as after a successful replacement renderer. `entity_types`, `is_living`, `player_models`, `has_mod_renderer` and `stock_layers` tell what renderers this load built. A target that is no living entity type, or a stock layer a renderer lacks, is refused by name. Asked on the client on every resource load, the first one and each reload, after the renderers resolve (`register_entity_renderers`): added layers and hidden stock layers don't carry over from one load to the next, so register them again each time. A mod's layer that panics in `submit` stays disabled when re-added with the same `Arc`. In the ordered body pass, layers submit in level join order, interleaved with general entity renderer submissions. If this registration listener panics or is phase-refused, none of its added layers or stock-layer hides take effect; later listeners still register in the same order.
 */
public final class Submit {
    public static final String ID = "submit";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private Submit() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
