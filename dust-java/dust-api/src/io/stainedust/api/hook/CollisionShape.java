package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The collision shape of the block state `state` at `pos` is being read for the collision query `query` (vanilla's `BlockBehaviour.getCollisionShape(state, level, pos, context)`), by an entity's move, a placement check or a projectile's path. `query` is vanilla's `EntityCollisionContext`, captured when the query was made: the entity's id and class, descending, placement, always-fluid, the main-hand item, and `is_above`. `shape` starts as `None`, which keeps the shape the block would otherwise have (its declared one, a context-keyed one, or the one its block entity published); a part that answers `Some(shape)` replaces it for this query with a block-local [`VoxelShape`]. Build it with `VoxelShape::try_from_boxes`, which rejects invalid geometry rather than imposing a box count. A Part that panics or traps loses only its answer; the previously accepted shape stands, and later Parts can still answer. It is asked on the owning tick thread for every query that meets the state, as vanilla asks `getCollisionShape` for every block of every sweep, so a change to the part's own state is seen by the next query. Fluid passage and face support never ask. It is given the loop `context` of the side that ticks the entity and takes no `Host`: the part answers from `query` and the state it keeps itself, keyed by the entity's id (or by `pos` and `query.dimension()`, the level the query is in) and synced to the client, which asks the same question for its own prediction. A collision query made inside the callback gets the empty-context answer, never a nested call. Diverges from upstream: new hook.
 */
public final class CollisionShape {
    public static final String ID = "collision_shape";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "BlockPart";
    public static final String EVENT = "event:CollisionShapeEvent";

    private CollisionShape() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
