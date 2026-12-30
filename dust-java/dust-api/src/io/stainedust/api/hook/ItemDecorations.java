package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Append an item's custom decorations after its default bar, cooldown and count. `draw` lends a [`GuiCanvas`](crate::GuiCanvas), not a full drawing context. The icon's top-left `(x, y)` is in the caller's local GUI pixels, outside the model-only squeeze. Inventory, hotbar and tooltip draws lend an identity pose. Appended draws belong to the enclosing group; use `draw.scope` to make just your decoration draws all-or-nothing. `draw.item_decorations` on this canvas or its children paints only the standard suffix, including the `item_bar` override. It does not invoke item decorators again. Use ordinary HUD or screen hooks for widgets, scenes, focus and narration. The NeoForge counterpart is `IItemDecorator.render`; registration through `RegisterItemDecorationsEvent` is a separate moment.
 */
public final class ItemDecorations {
    public static final String ID = "item_decorations";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:ItemDecorationsEvent";

    private ItemDecorations() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
