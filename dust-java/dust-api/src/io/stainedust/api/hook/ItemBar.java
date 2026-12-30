package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The small bar `GuiGraphicsExtractor.itemDecorations` draws under an item, wherever the game shows one: `bar` arrives holding vanilla's value (the damage bar, or a bundle's fullness already applied) and may be replaced (signed pixel width and RGB colour) or set to `None` to hide it. Vanilla's bar is 13 pixels wide when full; the foreground endpoint uses wrapping integer addition, as in `GuiGraphicsExtractor.itemBar`. Asked each frame a stack is drawn. Client-side.
 */
public final class ItemBar {
    public static final String ID = "item_bar";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:ItemBarEvent";

    private ItemBar() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
