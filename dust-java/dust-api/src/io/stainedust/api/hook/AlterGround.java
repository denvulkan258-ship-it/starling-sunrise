package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A tree's `alter_ground` decorator (`AlterGroundDecorator.place`, the podzol under a big spruce) is about to turn the ground around `positions`: the lowest of its trunk or roots (`logs` if it has no roots, `logs` and `roots` when they start level, else `roots`); only those at the first one's Y are placed around. `logs`, `leaves` and `roots` are the decorator context's lists, each sorted by Y. Set `provider` to your own `GroundProvider::Mod` to choose a canonical `BlockState` for the ground; to change it only where you like, wrap the provider you found and ask it for the rest, since several mods may each wrap the one before. Once per decorated tree, before any ground is placed; the hook itself draws nothing. Server-side, on the worldgen worker threads (and on the server thread when a sapling grows), with the server's worldgen `context`: no `Host`, no writes.
 */
public final class AlterGround {
    public static final String ID = "alter_ground";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:AlterGroundEvent";

    private AlterGround() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
