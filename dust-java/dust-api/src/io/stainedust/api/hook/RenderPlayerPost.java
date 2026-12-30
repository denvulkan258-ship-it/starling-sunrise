package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * After a player is drawn (NeoForge's `RenderPlayerEvent.Post`): once a frame for each player whose `render_player_pre` wasn't canceled, after its `render_living_post`, or right after its `render_living_pre` when only that one was canceled. `player`, `who` and `draw` are as `render_player_pre` has them, and what it draws is kept. `event.model` borrows the same final [`crate::FrameModel`] as `render_living_post`, read-only for the callback. Its poses and effective visibility include this draw's animation, Skin Customization and Pre edits. It is `None` if no body pose was produced, including when only Living Pre canceled. The player's name tag, leash, and the flames of a burning player and its shadow are each drawn in a later pass of the same frame, as in `render_living_post`. A canceled pre hook doesn't stop the flames or the shadow. In the ordered body pass, this player's pair finishes at its slot in level join order, before the next body submits, including bodies drawn by a general entity renderer.
 */
public final class RenderPlayerPost {
    public static final String ID = "render_player_post";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 5;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RenderPlayerPostEvent";

    private RenderPlayerPost() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
