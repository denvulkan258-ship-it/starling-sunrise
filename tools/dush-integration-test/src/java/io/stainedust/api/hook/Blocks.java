package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Declare blocks in code once at startup on each side, before resources load. Pass each `mod_api::Block` to `event.register`. The declaration belongs to the submitting package — in its own namespaces or in a content package it serves (`served_by`) — and works like `data/<id>/sunrise/block/<path>.json` in a content mod, including a block item unless disabled with `Block::with_item(false)`. Duplicate IDs across the host and served layers, and declarations into a `side = "server"` package's namespace, are refused. `register` returns a typed `DeclarationError` for invalid IDs or fields. The game records the refusal and stops startup even if a returning listener ignores it. A panic discards this listener's declarations and diagnostics without rejecting startup. Bare block IDs use the submitting mod ID; valid explicit names retain their namespace.
 */
@SideAnnotation(Side.SERVER)
public interface Blocks {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void blocks(java.lang.Object blocks, java.lang.Object modapi, CallbackInfo ci);
}