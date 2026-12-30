package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A dropped item reaches its lifespan on the server (`ItemEntity.tick`, NeoForge's `EventHooks.onItemExpire` / `ItemExpireEvent`), before removal. Every mod may set or add to `extra_life`, in ticks, which starts at zero, and may query or mutate the live item entity through `event.item` (including lending its stack with `event.item.with_stack(host, ...)` and reading entity state via `event.item.entity()`). This is an expiry attempt, not a removal notice: it runs even when a listener extends the item's life. The item's `lifespan` (default 6000) gets `extra_life` by signed 32-bit wrapping addition, then is clamped to `0..=32766` (`Short.MAX_VALUE - 1`) without rewinding `age`. If `age >= lifespan`, the item is discarded and `entity_leave_level` fires before the next drop ticks; otherwise this hook fires again at the updated lifespan. Extensions through this event cannot exceed a total lifespan of 32766 ticks; use unlimited or extended lifetime (`ItemDrop::UNLIMITED_LIFETIME`) for longer lifetimes.
 */
public final class ItemExpire {
    public static final String ID = "item_expire";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "";

    private ItemExpire() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
