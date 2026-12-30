package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * A criterion of a server player's advancement was granted or revoked, after its progress changed and before any completion rewards. A grant or revoke that changes nothing is not heard. `progress` is an owned snapshot of every criterion (including its stored grant date), the requirement groups and their completion at this exact mutation. It belongs to the mutated progress, including first-tick and reload grants queued by the server hub. During a nested player turn, a suspended player's hub record may contain displaced progress. A listener may retain a clone; later mutations do not change the snapshot.
 */
public final class PlayerAdvancementProgress {
    public static final String ID = "player_advancement_progress";
    public static final Side SIDE = Side.SERVER;
    public static final String CONTRACT = "listen";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:PlayerAdvancementProgressEvent";

    private PlayerAdvancementProgress() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
