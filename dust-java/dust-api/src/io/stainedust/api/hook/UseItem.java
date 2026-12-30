package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A player uses `stack` (right click) with `self.hand`: in the air, or on a block once `native_use_on` let it through, where `Item.use` starts. Runs on both logical sides after the global right-click event. Return an interaction result: Success swings on the client, SuccessServer swings on the server, Consume handles without swinging. Fail skips this item's use without swinging, then the off hand may be tried. None lets later Parts answer; if none answers, the item's own use runs. Some(Pass) skips later Parts and continues to the item's own use. TryWithEmptyHand is block-phase-only and is treated as Pass here. Cooldown items are skipped. A server-only answer does not stop the client's off-hand prediction. ClientHost permits reads and local effects, not authoritative writes. `hand` is the interaction hand of THIS click, including an instantaneous air use. Unlike this field, `living_used_item_hand` answers only during active item use. This is `PlayerInteractEvent.RightClickItem.getHand`. `player` is the clicking player's UUID and `player_entity_id` that player's entity id on this logical side: the acting player's on a server (a guest's own, never the host's), this client's own player on a client. They name who clicked from the event alone, unlike `players().acting_player()`, which only answers while the host has set the acting player. A client without this mod predicts vanilla here; the server corrects it.
 */
public final class UseItem {
    public static final String ID = "use_item";
    public static final Side SIDE = Side.BOTH;
    public static final String CONTRACT = "replace";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "";
    public static final String EVENT = "event:UseItemEvent";

    private UseItem() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
