package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `GuiGraphicsExtractor.componentHoverEffect`: the hover of the text component under the cursor, about to be drawn, in the chat, a book or a dialog. `hover` is the component's hover action: its text, an item or an entity. `x` and `y` are the cursor in GUI pixels. Set `cancel` and the game draws nothing for it: no text tooltip, no item tooltip and no entity lines. A mod can draw its own with `draw`. Left alone, a text hover is wrapped at half the screen's width (at least 200) as vanilla wraps it, an item hover draws its stack's tooltip (which asks `item_tooltip` and the `render_tooltip_*` hooks as any item tooltip does), and an entity hover shows its name, type and UUID while advanced tooltips are on. Asked each frame a hovered component shows, only while a mod listens. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface ComponentHover {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void componentHover(java.lang.Object draw, java.lang.Object hover, java.lang.Integer x, java.lang.Integer y, java.lang.Boolean cancel, CallbackInfo ci);
}