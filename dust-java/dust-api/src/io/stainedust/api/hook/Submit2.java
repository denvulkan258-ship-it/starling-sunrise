package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The code-defined renderers of entity types (NeoForge's `EntityRenderersEvent.RegisterRenderers`, `registerEntityRenderer`): `register(type, renderer)`, and every entity of the type `type` (`mymod:bolt`) in view is drawn by `EntityRenderer::submit` in place of the type's own drawing. A later registration for a type replaces the earlier one; a type the game does not know is logged with its id and draws nothing new. Asked once at start on the client, before resources load; the game resolves each type's renderer on every resource load. This build draws the registered renderers of content mods' thrown types, of the living types drawn as mobs (in place of the model and its vanilla layers), of primed TNT (in place of the flashing cube), of experience orbs (in place of the billboarded orb quad) and of paintings (in place of the painting's quads) and of item frames and glow item frames (in place of the frame model and the item or map on its face); general entity types draw only through their renderer, if registered. That renderer reads the published generation of synced attachments through `EntityRenderState::attachments`. Other entity families keep their own drawing, including the dragon and end crystals. General, living, primed TNT and experience orb renderers submit at each entity's slot in level join order. If this listener panics, none of its registrations take effect.
 */
public final class Submit2 {
    public static final String ID = "submit";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "";

    private Submit2() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
