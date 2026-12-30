package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A structure template is about to place the block `state` at `pos` mirrored by `mirror` (vanilla's `BlockBehaviour.mirror(BlockState, Mirror)`, which a block overrides to flip its own properties, as `state.mirror(mirror).rotate(rotation)` places it): `mirrored` starts at the game's own answer (vanilla's table, or a mod block's template's). Set it to another state of the same block to place that instead; the `rotate` hook then turns that state. A state of another block, or one the game does not have, is refused and the game's answer kept. Asked wherever `rotate` is for a mirrored template: world generation's structures, `/place template`, the structure block, and the template reads `LevelRef::visit_structure_template` visits; asked with `StructureMirror::None` too, as vanilla's `StructureTemplate.placeInWorld` calls `mirror(NONE)`. Server-side, on the worldgen worker threads and on the server thread, with the server's worldgen `context`: no `Host`, no writes; `context.state_property` reads a property of a state and `context.state_with_property` builds states. A panicking part is contained and the game's answer kept. Diverges from upstream: new hook.
 */
public final class Mirror {
    public static final String ID = "mirror";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "event:MirrorEvent";

    private Mirror() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
