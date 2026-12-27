package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * What clients get of the block entity at `pos` when its `id` is yours (`BlockEntity.getUpdateTag`): set `tag` to it, read from `entity` alone. Asked on the server whenever a chunk holding it is sent and whenever its block changes, on the server thread; a client's copy of the block entity (made by `block_entity` there) merges it into its `nbt`. Leave it unset to send no tag of yours. A block change puts the one-shot fields of `BlockEntityView::set_client_update_fields` over it, and sends them alone when it is unset.
 */
@SideAnnotation(Side.SERVER)
public interface BlockEntityUpdateTag {
    @DustHook(phase = DustHook.Phase.REPLACE)
    void blockEntityUpdateTag(java.lang.Object pos, java.lang.Object entity, java.util.Optional<java.lang.Object> tag, CallbackInfo ci);
}