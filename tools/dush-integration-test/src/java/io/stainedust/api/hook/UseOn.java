package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A player uses `stack` (right click) with `self.hand` on the block at `pos`, `face` the face clicked (`[0, 1, 0]` is the top), once the block itself let the click through (a chest still opens): where `ItemStack.useOn` starts. Both logical sides answer independently: a consuming client result ends the hand loop; only Success swings there. SuccessServer and Consume consume without a client swing. Fail ends the block path; Pass and TryWithEmptyHand fall through. A server-only answer does not stop the client's off-hand prediction. ClientHost permits reads and local effects, not authoritative writes. Cooldown items are skipped. `hand` and `hit` describe this click; `player` and `player_entity_id` identify its player on this side. Client prediction cannot invoke server services: ```compile_fail use mod_api::{ClientHost, prelude::*}; fn predict(host: &mut dyn ClientHost) { host.commands().run_command("say not a client prediction"); } ``` A client without this mod predicts vanilla here; the server corrects it.
 */
@SideAnnotation(Side.BOTH)
public interface UseOn {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void useOn(java.lang.Object stack, java.lang.Object pos, java.lang.Object face, java.lang.Object hand, java.lang.Object hit, java.math.BigInteger player, java.lang.Integer playerentityid, java.util.Optional<java.lang.Object> result, CallbackInfo ci);
}