package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player opens one of the game's own menus (`ServerPlayer.openMenu`; the job of NeoForge's `PlayerContainerEvent.Open`, which comes after the menu is open and cannot stop it): `kind` is the menu type (`minecraft:generic_9x3`, `minecraft:furnace`, `minecraft:crafting`, `minecraft:merchant`, `minecraft:anvil`, `minecraft:lectern`...; a horse's inventory is `minecraft:horse_inventory`) and `pos` the block it belongs to, none for a villager, a mount or a vehicle's chest. Heard after the checks that refuse the menu (a locked container, a spectator) and before the menu that was open closes. Set `cancel` and nothing opens: the open menu stays as it was and the click is spent. The player's state is swapped in for the call, so `host.players().acting_player()`, `PlayerRef::tell` and the item helpers reach them. Not heard: a menu a mod opens (`PlayerRef::open_chest_menu`, `PlayerRef::open_mod_menu`), the inventory screen, and the editors (sign, book, command block). Server-side, for every player of the world.
 */
public final class ContainerOpened {
    public static final String ID = "container_opened";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "cancel";
    public static final boolean CANCELLABLE = true;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:ContainerOpenedEvent";

    private ContainerOpened() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
