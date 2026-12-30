package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Propose inline images for one nonempty, translated text run in chat history or on either face of a sign, after legacy formatting and before wrapping, measuring and bidi reordering. Existing inline objects are not passed to the hook. The `run` is one resolved style span; ranges cannot cross spans or line breaks. Push UTF-8 byte ranges into `images`, in priority order. The first valid, nonoverlapping proposal wins in hook dispatch order. Missing sprites and invalid ranges are ignored, leaving the original characters available to later proposals. An accepted range draws one 8×8 `minecraft:gui` sprite or dynamic texture glyph with an advance of 8, using the span's color, or white when the span has none; on a sign, the sign's dye never tints it. Chat hover and click use the span's style at the glyph's displayed position. The source component, chat history and signatures, and sign editing are not changed. Cached layout can reuse answers while the text, resources, sprite geometry and enabled mods are unchanged. To animate a glyph, update the pixels of the same dynamic texture id. A sign draws a dynamic texture as a quad of its own, under the same one lookup rule as chat (a live dynamic texture of that id, then the atlas); one released after the sign's text was laid out draws the missing texture until the text is laid out again.
 */
public final class SubstituteInlineImages {
    public static final String ID = "substitute_inline_images";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:SubstituteInlineImagesEvent";

    private SubstituteInlineImages() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
