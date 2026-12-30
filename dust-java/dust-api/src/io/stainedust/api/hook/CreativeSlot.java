package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A creative-mode player sets a slot of their inventory from the creative screen (`ServerGamePacketListenerImpl.handleSetCreativeModeSlot`): `slot` is the inventory menu's slot (5 to 8 armour, 9 to 35 the inventory, 36 to 44 the hotbar, 45 the off hand; below 0 is a stack thrown out of the screen, which is dropped) and `item` (`minecraft:air` for an emptied slot) and `count` what is put there. Heard once the packet passed vanilla's checks (a creative player, a real slot, a valid stack) and before the slot changes or the stack drops. Set `cancel` and the packet is ignored. The player's state is swapped in for the call, so `host.players().acting_player()`, `PlayerRef::tell` and the item helpers reach them. Not heard: stacks a creative player gets other ways (middle-click pick block, `/give`). Server-side, for every player of the world.
 */
public final class CreativeSlot {
    public static final String ID = "creative_slot";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:CreativeSlotEvent";

    private CreativeSlot() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
