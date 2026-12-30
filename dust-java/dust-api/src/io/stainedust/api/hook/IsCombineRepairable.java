package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * NeoForge's `IItemExtension.isCombineRepairable`: may two of `stack`'s item be combined in a crafting grid to repair it (`RepairItemRecipe.canCombine`)? `repairable` arrives with vanilla's answer, whether the stack has durability (`minecraft:max_damage` and `minecraft:damage`); set it `true` or `false`. It is asked for each of the two stacks, once they are found to be single stacks of the same item, and both must answer `true`. A `true` for a stack with no durability (a maximum damage of 0) is refused with a warning, and vanilla's `false` is kept, because the result needs a positive maximum. The anvil's combining of two of the same item keeps vanilla's test and doesn't ask. It is asked on both sides, wherever the grid's result is matched: a crafting table, the inventory grid, a crafter and the client's own result. Only the `ItemPart`s attached to `stack`'s item are asked. It is given the loop `context` of the side that runs the match and takes no `Host`, so answer from the stack and `context` alone, and fast: a match may ask it many times. With no part on the stack's item the cost is one table lookup, and the stack isn't converted. The contract beyond the method's name and parameters is Sunrise's reading, not checked against NeoForge's. Diverges from upstream: new hook. A client without this mod predicts vanilla here; the server corrects it. Read the borrowed stack with `get`; call `project` only to keep an owned copy.
 */
public final class IsCombineRepairable {
    public static final String ID = "is_combine_repairable";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "ItemPart";
    public static final String EVENT = "event:IsCombineRepairableEvent";

    private IsCombineRepairable() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
