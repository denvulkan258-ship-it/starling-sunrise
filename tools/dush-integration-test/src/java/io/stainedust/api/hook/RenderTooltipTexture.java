package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `RenderTooltipEvent.Texture`: the look of a tooltip box about to be drawn. Set `texture` to a tooltip style (`<namespace>:<name>`) and the box draws as vanilla draws a `tooltip_style`: the GUI sprites `<namespace>:tooltip/<name>_background` and `<namespace>:tooltip/<name>_frame` from the resource packs, each nine-sliced as its `gui.scaling` says or stretched without one. A style whose background or frame no pack has keeps the fills, where vanilla draws the missing texture. Left `None`, the box is Sunrise's solid fills, in `background` and the `border_top` to `border_bottom` gradient, as ARGB. `stack` is the item the tooltip describes, `None` for a text tooltip. Asked each frame a tooltip shows, only while a mod listens. Client-side.
 */
@SideAnnotation(Side.CLIENT)
public interface RenderTooltipTexture {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void renderTooltipTexture(java.util.Optional<java.lang.Object> stack, java.util.Optional<java.lang.Object> texture, java.lang.Integer background, java.lang.Integer bordertop, java.lang.Integer borderbottom, CallbackInfo ci);
}