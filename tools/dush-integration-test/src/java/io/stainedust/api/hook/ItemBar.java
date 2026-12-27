package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The small bar `GuiGraphicsExtractor.itemDecorations` draws under an item, wherever the game shows one: `bar` arrives holding vanilla's value (the damage bar, or a bundle's fullness already applied) and may be replaced (signed pixel width and RGB colour) or set to `None` to hide it. Vanilla's bar is 13 pixels wide when full; the foreground endpoint uses wrapping integer addition, as in `GuiGraphicsExtractor.itemBar`. Asked each frame a stack is drawn. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface ItemBar {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void itemBar(java.lang.Object stack, java.util.Optional<io.stainedust.api.tuple.Pair<java.lang.Integer,java.lang.Integer>> bar, CallbackInfo ci);
}