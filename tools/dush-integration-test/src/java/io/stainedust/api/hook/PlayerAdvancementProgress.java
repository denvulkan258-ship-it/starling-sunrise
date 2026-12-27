package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A criterion of a server player's advancement was granted or revoked, after its progress changed and before any completion rewards. A grant or revoke that changes nothing is not heard. `progress` is an owned snapshot of every criterion (including its stored grant date), the requirement groups and their completion at this exact mutation. It belongs to the mutated progress, including first-tick and reload grants queued by the server hub. During a nested player turn, a suspended player's hub record may contain displaced progress. A listener may retain a clone; later mutations do not change the snapshot.
 */
@SideAnnotation(Side.SERVER)
public interface PlayerAdvancementProgress {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void playerAdvancementProgress(java.math.BigInteger player, java.lang.Integer playerentityid, java.lang.String name, java.lang.String advancement, java.lang.String criterion, java.lang.Object progresstype, java.lang.Object progress, CallbackInfo ci);
}