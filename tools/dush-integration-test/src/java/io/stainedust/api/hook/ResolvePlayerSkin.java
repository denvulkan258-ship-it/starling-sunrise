package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Select the local player's skin texture and model together, at vanilla's `AbstractClientPlayer.getSkin` moment. Asked once per frame with a local avatar, before the third-person body and skin layers, first-person arms and inventory previews are extracted. Client-side, with a read-only host; it does not change the player's profile, cape, tab-list entry or what other clients see. `selection` starts at `None`. Listeners share it in dispatch order: leave it unchanged, replace it, or clear it. The final answer applies only to this frame. An absent, released or non-64×64 dynamic texture keeps both vanilla values. The game copies the texture's pixels into the player's skin slot on the GPU each frame it is selected.
 */
@SideAnnotation(Side.CLIENT)
public interface ResolvePlayerSkin {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void resolvePlayerSkin(java.util.Optional<java.lang.Object> selection, CallbackInfo ci);
}