package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A structure template is about to place the block `state` at `pos` turned by `rotation` (`IBlockExtension.rotate`, where vanilla runs `state.mirror(mirror).rotate(rotation)`): `state` is already mirrored, by the game and the `mirror` hook, and `rotated` starts at the game's own answer (vanilla's table, or a mod block's template's). Set it to another state of the same block to place that instead. A state of another block, or one the game does not have, is refused and the game's answer kept. Asked for every block a template places: world generation's structures, `/place template`, the structure block and the jigsaw pieces that join them, and the template reads `LevelRef::visit_structure_template` visits. Server-side, on the worldgen worker threads and on the server thread, with the server's worldgen `context`: no `Host`, no writes; `context.state_property` reads a property of a state and `context.state_with_property` builds states. A panicking part is contained and the game's answer kept. Diverges from upstream: new hook.
 */
@SideAnnotation(Side.SERVER)
public interface Rotate {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void rotate(java.lang.Object state, java.lang.Object pos, java.lang.Object rotation, java.lang.Object rotated, CallbackInfo ci);
}