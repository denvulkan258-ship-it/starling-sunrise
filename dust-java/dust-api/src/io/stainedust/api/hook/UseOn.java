package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player uses `stack` (right click) with `self.hand` on the block at `pos`, `face` the face clicked (`[0, 1, 0]` is the top), once the block itself let the click through (a chest still opens): where `ItemStack.useOn` starts. Both logical sides answer independently: a consuming client result ends the hand loop; only Success swings there. SuccessServer and Consume consume without a client swing. Fail ends the block path; Pass and TryWithEmptyHand fall through. A server-only answer does not stop the client's off-hand prediction. ClientHost permits reads and local effects, not authoritative writes. Cooldown items are skipped. `hand` and `hit` describe this click; `player` and `player_entity_id` identify its player on this side. Client prediction cannot invoke server services: ```compile_fail use mod_api::{ClientHost, prelude::*}; fn predict(host: &mut dyn ClientHost) { host.commands().run_command("say not a client prediction"); } ``` A client without this mod predicts vanilla here; the server corrects it.
 */
public final class UseOn {
    public static final String ID = "use_on";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:UseOnEvent";

    private UseOn() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
