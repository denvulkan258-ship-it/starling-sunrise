package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Sunrise addition: no NeoForge counterpart. Fired once per container fill, each half of a double chest separately, on the rolled list in roll order before shuffle, splitting and slot placement. Add, replace or remove drops; empty stacks are dropped. Stacks over their item's maximum are trimmed at placement, after the hook; overflow that cannot fit is discarded. The opener is named only when a player's open starts the fill. Other accesses (including an `ItemPlace::EntitySlot` read, even during a player action) give None. The origin is the block's centre or the container entity's position. Already filled containers and block or mob drops do not fire this hook. Listeners run in dispatch order, each seeing the previous list, after loot_table_load's changes. The level Host provides reads only; only the drop list is writable. Non-negative damage within the signed integer range is accepted even above an item's maximum. The drop list checks each edit that supplies a stack. A refusal returns an error and warns without undoing other edits. A panic undoes only the panicking listener's edits. Listeners use their own randomness. With no listener, the roll and placement random draws remain unchanged.
 */
public final class ContainerLootFilled {
    public static final String ID = "container_loot_filled";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 3;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ContainerLootFilled() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
