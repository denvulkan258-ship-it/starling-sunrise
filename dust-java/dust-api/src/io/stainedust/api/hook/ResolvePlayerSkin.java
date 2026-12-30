package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Select the local player's skin texture and model together, at vanilla's `AbstractClientPlayer.getSkin` moment. Asked once per frame with a local avatar, before the third-person body and skin layers, first-person arms and inventory previews are extracted. Client-side, with a read-only host; it does not change the player's profile, cape, tab-list entry or what other clients see. `selection` starts at `None`. Listeners share it in dispatch order: leave it unchanged, replace it, or clear it. The final answer applies only to this frame. An absent, released or non-64×64 dynamic texture keeps both vanilla values. The game copies the texture's pixels into the player's skin slot on the GPU each frame it is selected.
 */
public final class ResolvePlayerSkin {
    public static final String ID = "resolve_player_skin";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 1;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ResolvePlayerSkinEvent";

    private ResolvePlayerSkin() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
