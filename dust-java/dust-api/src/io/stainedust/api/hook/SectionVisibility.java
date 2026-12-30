package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A chunk section in the player's current level is about to mesh: return one `SectionVisibility` or `None`. `input` is the raw section with its one-block border, read before any mod hid a state. `SectionCell::State` gives the canonical `BlockState`. Biome reads give the stored registered key, or `None` for a missing column or an unresolved biome slot. Asked on the client world thread before the section goes to a meshing worker, including remeshes after a neighbouring column arrives or unloads, a resource reload, or `ClientHost::refresh_render_visibility`. A first all-air compile is skipped if no mod contributes section geometry. Other levels drawn through level views do not call this hook. Answers only take away, and every mod's are combined, so no mod brings back what another hid. An answer that breaks a bound is refused whole, logged once, and the section draws without it. With no mod listening, the mesher pays nothing.
 */
public final class SectionVisibility {
    public static final String ID = "section_visibility";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:SectionVisibilityEvent";

    private SectionVisibility() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
