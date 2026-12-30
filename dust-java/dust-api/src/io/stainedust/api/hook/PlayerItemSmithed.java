package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * `PlayerEvent.ItemSmithedEvent`: a server player took `result` from a smithing table (`SmithingMenu.onTake`, or `onQuickCraft` for a shift-click): `player` is their UUID and `player_entity_id` their network id, `inputs` the template, base and addition as they were before the take used them (`None` for an empty slot). It comes once the click is done, so the menu already holds the used inputs, but before the table sounds. Server-side.
 */
public final class PlayerItemSmithed {
    public static final String ID = "player_item_smithed";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerItemSmithedEvent";

    private PlayerItemSmithed() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
