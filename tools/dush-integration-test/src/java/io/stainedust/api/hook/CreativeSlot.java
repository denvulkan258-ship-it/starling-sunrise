package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A creative-mode player sets a slot of their inventory from the creative screen (`ServerGamePacketListenerImpl.handleSetCreativeModeSlot`): `slot` is the inventory menu's slot (5 to 8 armour, 9 to 35 the inventory, 36 to 44 the hotbar, 45 the off hand; below 0 is a stack thrown out of the screen, which is dropped) and `item` (`minecraft:air` for an emptied slot) and `count` what is put there. Heard once the packet passed vanilla's checks (a creative player, a real slot, a valid stack) and before the slot changes or the stack drops. Set `cancel` and the packet is ignored. The player's state is swapped in for the call, so `host.players().acting_player()`, `PlayerRef::tell` and the item helpers reach them. Not heard: stacks a creative player gets other ways (middle-click pick block, `/give`). Server-side, for every player of the world.
 */
@SideAnnotation(Side.SERVER)
public interface CreativeSlot {
    @DustHook(phase = DustHook.Phase.CANCEL)
    void creativeSlot(java.math.BigInteger player, java.lang.String name, java.lang.Integer slot, java.lang.String item, java.lang.Integer count, java.lang.Boolean cancel, CallbackInfo ci);
}