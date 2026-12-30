package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `RenderTooltipEvent.Texture`: the look of a tooltip box about to be drawn. Set `texture` to a tooltip style (`<namespace>:<name>`) and the box draws as vanilla draws a `tooltip_style`: the GUI sprites `<namespace>:tooltip/<name>_background` and `<namespace>:tooltip/<name>_frame` from the resource packs, each nine-sliced as its `gui.scaling` says or stretched without one. A style whose background or frame no pack has keeps the fills, where vanilla draws the missing texture. Left `None`, the box is Sunrise's solid fills, in `background` and the `border_top` to `border_bottom` gradient, as ARGB. `stack` is the item the tooltip describes, `None` for a text tooltip. Asked each frame a tooltip shows, only while a mod listens. Client-side.
 */
public final class RenderTooltipTexture {
    public static final String ID = "render_tooltip_texture";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RenderTooltipTextureEvent";

    private RenderTooltipTexture() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
