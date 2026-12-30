package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A simulating entity's downward block collision asks for the contacted state's restitution (`IBlockExtension.getBounceRestitution`, through `IEntityExtension.getBlockBounciness`). `event.state` and `event.pos` are the pair selected by `Entity.move` at `getOnPosLegacy`. That position uses the supporting block's column but need not be the supporting cell. `event.entity` is the entity's id and `event.kind` is its type. Set `event.factor` to change the block's coefficient, seeded with the block's own value. For a nonliving entity the block's factor is multiplied by `0.8` in `f32` before comparing it with the entity's bounciness. Non-finite edits are ignored; a zero factor does not veto the entity's own bounciness. The query is skipped for a fall no faster than effective gravity, a body suppressing bounce, or a state in `#minecraft:suppresses_bounce`. This is distinct from `bounce_on`, which runs after the bounce is decided. The read-only `LevelSide` is the side simulating the movement. Register on both sides and answer as a pure function of the event and level: prediction and replay may ask again. No random draws, persistent writes or counters should change an answer. Only Parts on the selected state are asked; a client interpolating packets does not query a block.
 */
public final class BounceRestitution {
    public static final String ID = "bounce_restitution";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "event:BounceRestitutionEvent";

    private BounceRestitution() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
