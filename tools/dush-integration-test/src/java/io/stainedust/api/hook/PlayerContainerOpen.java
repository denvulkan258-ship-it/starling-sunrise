package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * `player` (`name`) opened a menu (NeoForge's `PlayerContainerEvent.Open`, posted when `ServerPlayer.openMenu` sets the new `containerMenu`): any menu, vanilla or a mod's. `menu_type` is the menu type's name (`minecraft:generic_9x3`, `minecraft:furnace`, `minecraft:merchant`, `minecraft:crafting`, `minecraft:lectern`, a mod's own), `pos` the block it is of in `dimension` (none for a trade, a vehicle's, a mod's native menu or a mount's inventory, which has no menu type in vanilla and is told as `sunrise:mount_inventory`). The player's own inventory is not one, nor is failed construction. Heard synchronously after construction, the open packet is queued and full contents sent, with the new menu already current. Replacing a menu follows its close; even inside one tick, open precedes `player_container_close`. `menu` is the current menu handle, valid during this call, as returned by `PlayerRef::container_menu`. It is `None` for unsupported menus such as crafting tables, merchants, workstations, lecterns and mount inventories. A supported menu keeps its handle when backing indices are permanently excluded; its slot methods still refuse those indices. The player's state is swapped in. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerContainerOpen {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerContainerOpen(java.math.BigInteger player, java.lang.String name, java.lang.String dimension, java.lang.String menutype, java.util.Optional<java.lang.Object> pos, java.util.Optional<java.lang.Object> menu, CallbackInfo ci);
}