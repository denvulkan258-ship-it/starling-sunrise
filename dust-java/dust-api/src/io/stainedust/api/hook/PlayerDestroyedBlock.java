package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player's break removed the block `state` from `pos`: the `Block.destroy(level, pos, state)` call `ServerPlayerGameMode.destroyBlock` makes only after `Level.removeBlock` succeeded, before a creative player's return and `playerDestroy`'s drops. `state` is the block the removal took out, read just before it: what `playerWillDestroy` left there (a cracked decorated pot; a disarmed tripwire, where vanilla passes `Block.destroy` the armed one) or what a `break_block` listener put there. `block_entity` is the saved data of the block entity that stood at `pos` (`BlockEntity.saveWithoutMetadata`, read with `state`), none for a block without one; the entity itself is gone from the level by now, so a live handle would be stale. The level is writable. On the server, for every player of the world: the helpers read the acting one. Not heard for a break `break_block` canceled, nor for a break the level makes (a piston, water, an explosion). Also heard on the breaking client, as a `HostSide::Client`: the `Block.destroy` call `MultiPlayerGameMode.destroyBlock` makes right after the local player's predicted removal succeeded, for local effects only (particles, sounds), with no authoritative writes. There `state` is vanilla's `oldState`, the block read before `playerWillDestroy`, where the server's is what `playerWillDestroy` left, and `block_entity` is always none: the client holds no saved data of the server's. It is not heard on the client for another player's break, nor for a prediction that was refused. A listener that must stay server-only matches `HostSide::Server`.
 */
public final class PlayerDestroyedBlock {
    public static final String ID = "player_destroyed_block";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private PlayerDestroyedBlock() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
