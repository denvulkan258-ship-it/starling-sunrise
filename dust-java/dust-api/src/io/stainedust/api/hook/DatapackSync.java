package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Collect recipe types once the joining player exists, after admission and before that player's recipes are sent. On reload, asked once per online player, at most once per player per reload, before their recipes are re-sent. With nobody online this hook is not asked. `player` always identifies the recipient. Configuration tags precede admission. Only this player's Sunrise client receives the selected recipes; vanilla clients receive nothing new. Recipes using a vanilla serializer carry the server's resolved item candidates, not the source's ingredient definitions or bound predicates. A mod serializer still writes its own recipe content. An empty answer retains the client's own recipes, or restores them after an earlier nonempty answer.
 */
public final class DatapackSync {
    public static final String ID = "datapack_sync";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 2;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:DatapackSyncEvent";

    private DatapackSync() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
