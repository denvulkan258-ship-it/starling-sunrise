package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The mob's mod goals, added to its two selectors as `GoalSelector.addGoal` does in vanilla's `registerGoals`: fresh at every construction, so a goal's state is never saved. Branch on the mob with `event.goals.mob()`. Staged at `Mob` construction and dispatched with a scoped server host at the owning server boundary; the listener's transactional writes and the staged goals apply together, and apply refuses without recomputing if the mob or its selectors changed while listeners ran. Server-side.
 */
@SideAnnotation(Side.SERVER)
public interface RegisterGoals {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void registerGoals(java.lang.Object goals, CallbackInfo ci);
}