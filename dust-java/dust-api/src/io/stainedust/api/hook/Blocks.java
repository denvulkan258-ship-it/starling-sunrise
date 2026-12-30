package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Declare blocks in code once at startup on each side, before resources load. Pass each `mod_api::Block` to `event.register`. The declaration belongs to the submitting package — in its own namespaces or in a content package it serves (`served_by`) — and works like `data/<id>/sunrise/block/<path>.json` in a content mod, including a block item unless disabled with `Block::with_item(false)`. Duplicate IDs across the host and served layers, and declarations into a `side = "server"` package's namespace, are refused. `register` returns a typed `DeclarationError` for invalid IDs or fields. The game records the refusal and stops startup even if a returning listener ignores it. A panic discards this listener's declarations and diagnostics without rejecting startup. Bare block IDs use the submitting mod ID; valid explicit names retain their namespace.
 */
public final class Blocks {
    public static final String ID = "blocks";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 5;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:BlocksEvent";

    private Blocks() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
