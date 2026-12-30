package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * On an authoritative server, the explosion resistance of the block `state` at `pos` against `explosion` (`IBlockExtension.getExplosionResistance`), asked as a ray of the blast enters the block (`ExplosionDamageCalculator.getBlockExplosionResistance`). The answer replaces only the block's own value (`BlockProperties.explosion_resistance`); vanilla combines it with the cell's fluid via `max` (`0.0` for empty fluid, `100.0` for water or lava). What vanilla applies after the block's value keeps winning: a respawn anchor's water cell, a TNT minecart's rails and the blocks under them (never asked) and a dangerous wither skull's 0.8 cap. Any finite answer is accepted (negative answers combine with the cell's fluid resistance via `max`); a non-finite answer is refused and the block's own value is used; a panicking part is contained and the block's own value is used. A ray asks once per block it enters, so keep the answer a pure function of the inputs. The level is read-only. With no part attached to the state, the cost is one table lookup. Diverges from upstream: new hook.
 */
public final class ExplosionResistance {
    public static final String ID = "explosion_resistance";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:ExplosionResistanceEvent";

    private ExplosionResistance() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
