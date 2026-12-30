package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * The synchronized `tag` has been merged into this client's block entity. `source` distinguishes chunk data from a later update packet. Empty chunk compounds send no notice; empty update-packet compounds do. Absent tags send no notice. Called once for each accepted tag, only for a matching mod block entity that the client created. `event.subject` is a [`BlockEntityClientReadScope`](mod_api::BlockEntityClientReadScope): `with_view` lends a read-only view of the resident block entity with the merged data already applied, and `host()` borrows `&dyn ClientHost`. This notice cannot change the received tag. Missing tags and vanilla block entities call nothing. Related NeoForge receive paths `IBlockEntityExtension.onDataPacket` and `handleUpdateTag` perform loading; they are not counterparts of this notice, which runs after the merge.
 */
public final class BlockEntityDataReceived {
    public static final String ID = "block_entity_data_received";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "BlockEntityPart";
    public static final String EVENT = "event:BlockEntityDataReceivedEvent";

    private BlockEntityDataReceived() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
